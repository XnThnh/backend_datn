package com.example.QLNH.dao;

import com.example.QLNH.model.DonHang;
import com.example.QLNH.model.HoaDon;
import com.example.QLNH.model.NhaHang;
import com.example.QLNH.model.NhanVien;
import com.example.QLNH.repository.HoaDonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HoaDonDao {

    @Autowired
    private HoaDonRepository hoaDonRepository;

    public HoaDon taoHoaDon(DonHang donHang, NhanVien nhanVien, NhaHang nhaHang, int tongTien, String phuongThuc){
        HoaDon hoaDon = new HoaDon();
        hoaDon.setThoiGian(LocalDateTime.now());
        hoaDon.setTongTien(tongTien);
        hoaDon.setDonHang(donHang);
        hoaDon.setPhuongThuc(phuongThuc);
        hoaDon.setNhanVien(nhanVien);
        hoaDon.setNhaHang(nhaHang);
        if(phuongThuc.equals("Tiền mặt")) hoaDon.setTrangThai("Đã thanh toán");
        else hoaDon.setTrangThai("Chưa thanh toán");
        hoaDonRepository.save(hoaDon);
        return hoaDon;
    }

    public List<HoaDon> layDSHoaDonTheoNhaHang(int maNH){
        //return hoaDonRepository.findAllByNhaHang_MaNH(maNH);
        List<HoaDon> ds = hoaDonRepository.findAllByNhaHang_MaNH(maNH).reversed();
        return ds;
    }

    public List<HoaDon> layDSHoaDonTheoNhanVien(int maNV){
        //return hoaDonRepository.findAllByNhanVien_MaNV(maNV);
        List<HoaDon> ds = hoaDonRepository.findAllByNhanVien_MaNV(maNV).reversed();
        return ds;
    }

    public HoaDon layHoaDonTheoID(int id){
        return hoaDonRepository.findById(id).orElseThrow();
    }

    public HoaDon capNhatHoaDon(HoaDon hoaDon){
        return hoaDonRepository.save(hoaDon);
    }
}
