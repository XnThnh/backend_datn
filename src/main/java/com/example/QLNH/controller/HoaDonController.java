package com.example.QLNH.controller;

import com.example.QLNH.dao.HoaDonDao;
import com.example.QLNH.model.DonHang;
import com.example.QLNH.model.HoaDon;
import com.example.QLNH.model.NhaHang;
import com.example.QLNH.model.NhanVien;
import com.example.QLNH.repository.DonHangRepository;
import com.example.QLNH.repository.NhaHangRepository;
import com.example.QLNH.repository.NhanVienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hoadon")
public class HoaDonController {
    @Autowired
    private HoaDonDao hoaDonDao;

    @Autowired
    private DonHangRepository donHangRepo;

    @Autowired
    private NhanVienRepository nhanVienRepo;

    @Autowired
    private NhaHangRepository nhaHangRepo;

    @PostMapping("/tao")
    public HoaDon taoHoaDon(
            @RequestParam int maDonHang,
            @RequestParam int maNhanVien,
            @RequestParam int maNhaHang,
            @RequestParam int tongTien,
            @RequestParam String phuongThuc
    ) {
        DonHang donHang = donHangRepo.findById(maDonHang).orElse(null);
        NhanVien nhanVien = nhanVienRepo.findById(maNhanVien).orElse(null);
        NhaHang nhaHang = nhaHangRepo.findById(maNhaHang).orElse(null);

        if (donHang == null || nhanVien == null || nhaHang == null) {
            return null;
        }
        return hoaDonDao.taoHoaDon(donHang, nhanVien,nhaHang,tongTien, phuongThuc);
    }

    @GetMapping("/laydstheonv")
    public List<HoaDon> layDSTheoNV(@RequestParam int maNV){
        return hoaDonDao.layDSHoaDonTheoNhanVien(maNV);
    }

    @GetMapping("/laydstheonh")
    public List<HoaDon> layDSTheoNH(@RequestParam int maNH){
        return hoaDonDao.layDSHoaDonTheoNhaHang(maNH);
    }

    @GetMapping("/layhdtheoid")
    public HoaDon layHoaDonTheoID(@RequestParam int id){
        return hoaDonDao.layHoaDonTheoID(id);
    }

    @PutMapping("/capnhat")
    public HoaDon capNhatHoaDon(@RequestBody HoaDon hoaDon){
        return hoaDonDao.capNhatHoaDon(hoaDon);
    }
}
