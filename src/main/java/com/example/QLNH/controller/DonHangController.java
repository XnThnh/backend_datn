package com.example.QLNH.controller;

import com.example.QLNH.dao.DonHangDao;
import com.example.QLNH.dao.MonAnDAO;
import com.example.QLNH.model.DonHang;
import com.example.QLNH.model.MonAn;
import com.example.QLNH.model.MonAnFirebase;
import com.example.QLNH.model.MonAnTrongDonHang;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/donhang")
public class DonHangController {
    @Autowired
    private DonHangDao donHangDao;

    @Autowired
    private MonAnDAO monAnDAO;

    @PostMapping("/tao")
    public DonHang taoDonHangVaThemMon(
            @RequestParam int manv,
            @RequestParam int maBan,
            @RequestBody List<MonAnFirebase> listMonAnTuFireBase
    ) {
        List<MonAnTrongDonHang> listMonAn = convertMonAn(listMonAnTuFireBase);
        DonHang donHang = donHangDao.taoDonHang(manv, maBan, listMonAn);
        return donHang;
    }


    @PostMapping("/themmon")
    public DonHang themMonVaoDon(@RequestParam int donHangID,@RequestBody List<MonAnFirebase> listMonAnTuFireBase) {
        List<MonAnTrongDonHang> listMonAn = convertMonAn(listMonAnTuFireBase);
        return donHangDao.themMonVaoDon(donHangID,listMonAn);
    }

    @GetMapping("/laymonantheodon")
    public List<MonAnTrongDonHang> layDSMonAn(@RequestParam int maDonHang){
        return donHangDao.layDSMonTheoDon(maDonHang);
    }

    private List<MonAnTrongDonHang> convertMonAn(List<MonAnFirebase> monAnFirebaseList){
        if(!monAnFirebaseList.isEmpty()){
            List<MonAnTrongDonHang> list = new ArrayList<>();
            for(MonAnFirebase monAnFirebase: monAnFirebaseList){
                MonAnTrongDonHang monAnTrongDonHang = new MonAnTrongDonHang();
                monAnTrongDonHang.setTrangThai("");
                monAnTrongDonHang.setDonGia(monAnFirebase.getGiaMonAn());
                monAnTrongDonHang.setSoLuong(monAnFirebase.getSoLuong());
                monAnTrongDonHang.setMonAn(monAnDAO.layMonAnTheoID(monAnFirebase.getId()));
                list.add(monAnTrongDonHang);
            }
            return list;
        }
        return new ArrayList<>();
    }
}
