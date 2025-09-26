package com.example.QLNH.controller;

import com.example.QLNH.dao.NhanVienDao;
import com.example.QLNH.model.NhanVien;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nhanvien")
public class NhanVienController {

    @Autowired
    private NhanVienDao nhanVienDao;

    @GetMapping("/dangnhap/{fireBaseUID}")
    public NhanVien dangNhap(@PathVariable String fireBaseUID){
        return nhanVienDao.dangNhap(fireBaseUID);
    }

    @GetMapping("/getByNH/{maNH}")
    public List<NhanVien> getDanhSachNhanVienByMaNH(@PathVariable int maNH) {
        return nhanVienDao.getDanhSachNhanVienByMaNH(maNH);
    }

    // Tim 1 NV theo MaNV (Tra ve NhanVien hoac null)
    @GetMapping("/getByMaNV/{maNV}")
    public NhanVien getNhanVienById(@PathVariable int maNV) { // <-- Tra ve NhanVien
        if(nhanVienDao.findById(maNV).isPresent()){
            return nhanVienDao.findById(maNV).get();
        }
        return null;
    }

    // Them NhanVien - Nhan object NhanVien trong Body (JSON), Tra ve NhanVien da luu
    @PostMapping
    public NhanVien themNhanVien(@RequestBody NhanVien nhanVien) { // <-- Tra ve NhanVien
        NhanVien nhanVienDaLuu = nhanVienDao.saveNhanVien(nhanVien); // <-- Goi DAO save
        return nhanVienDaLuu;
    }

    @PutMapping("/{maNV}")
    public NhanVien capNhatNhanVien(@PathVariable int maNV, @RequestBody NhanVien nhanVienCapNhat) { // <-- Tra ve NhanVien
        nhanVienCapNhat.setMaNV(maNV);
        NhanVien nhanVienDaCapNhat = nhanVienDao.saveNhanVien(nhanVienCapNhat);
        return nhanVienDaCapNhat;
    }


    @DeleteMapping("/{maNV}")
    public void xoaNhanVien(@PathVariable int maNV) { // <-- Tra ve void
        nhanVienDao.deleteNhanVien(maNV); // <-- Goi DAO delete
    }

}
