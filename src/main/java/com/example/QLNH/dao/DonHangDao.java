package com.example.QLNH.dao;

import com.example.QLNH.model.Ban;
import com.example.QLNH.model.DonHang;
import com.example.QLNH.model.MonAnTrongDonHang;
import com.example.QLNH.model.NhanVien;
import com.example.QLNH.repository.BanRepository;
import com.example.QLNH.repository.DonHangRepository;
import com.example.QLNH.repository.MonAnTrongDonHangRepository;
import com.example.QLNH.repository.NhanVienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DonHangDao {

    @Autowired
    private DonHangRepository donHangRepository;

    @Autowired
    private MonAnTrongDonHangRepository monAnTrongDonHangRepository;

    @Autowired
    private NhanVienRepository nhanVienRepository;

    @Autowired
    private BanRepository banRepository;

    public DonHang taoDonHang(int manv, int maBan, List<MonAnTrongDonHang> listMonAn) {
        NhanVien nhanVien = nhanVienRepository.findById(manv).orElseThrow();
        Ban ban = banRepository.findById(maBan).orElseThrow();

        DonHang donHang = new DonHang(0, ban, nhanVien, "", nhanVien.getNhaHang());
        donHangRepository.save(donHang);

        for (MonAnTrongDonHang monAn : listMonAn) {
            monAn.setDonHang(donHang);
            monAnTrongDonHangRepository.save(monAn);
        }

        return donHang;
    }

    public DonHang themMonVaoDon(int donHangID,List<MonAnTrongDonHang> listMonAn){
        DonHang donHang = donHangRepository.findById(donHangID).orElseThrow();
        // Lấy danh sách món hiện tại trong đơn
        List<MonAnTrongDonHang> danhSachHienTai = monAnTrongDonHangRepository.findAll()
                .stream()
                .filter(mon -> mon.getDonHang().getMaDonHang() == donHangID)
                .collect(Collectors.toList());

        for (MonAnTrongDonHang monMoi : listMonAn) {
            // Tìm xem món này đã tồn tại trong đơn chưa
            MonAnTrongDonHang monTonTai = null;
            for (MonAnTrongDonHang mon : danhSachHienTai) {
                if (mon.getMonAn().getId() == monMoi.getMonAn().getId()) {
                    monTonTai = mon;
                    break;
                }
            }

            if (monTonTai != null) {
                // Cập nhật số lượng nếu đã có
                monTonTai.setSoLuong(monTonTai.getSoLuong() + monMoi.getSoLuong());
                monAnTrongDonHangRepository.save(monTonTai);
            } else {
                // Thêm mới nếu chưa có
                monMoi.setDonHang(donHang);
                monAnTrongDonHangRepository.save(monMoi);
            }
        }

        return donHang;
    }

    public List<MonAnTrongDonHang> layDSMonTheoDon(int maDonHang){
        return monAnTrongDonHangRepository.findByDonHang_MaDonHang(maDonHang);
    }
}
