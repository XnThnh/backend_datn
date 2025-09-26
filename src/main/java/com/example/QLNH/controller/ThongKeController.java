package com.example.QLNH.controller;

import com.example.QLNH.repository.HoaDonRepository;
import com.example.QLNH.repository.MonAnTrongDonHangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/thongke")
public class ThongKeController {

    @Autowired
    private MonAnTrongDonHangRepository monAnTrongDonHangRepo;

    @Autowired
    private HoaDonRepository hoaDonRepo;

    @GetMapping("/monan")
    public List<Map<String, Object>> thongKeMonAn() {
        return monAnTrongDonHangRepo.thongKeMonAnBanChay();
    }

    @GetMapping("/doanhthu")
    public List<Map<String, Object>> thongKeDoanhThuNhanVien() {
        return hoaDonRepo.thongKeDoanhThuNhanVien();
    }
}
