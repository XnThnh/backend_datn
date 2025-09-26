package com.example.QLNH.controller;

import com.example.QLNH.dao.DanhMucDAO;
import com.example.QLNH.model.DanhMuc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/danhmuc")
public class DanhMucController {

    @Autowired
    private DanhMucDAO danhMucDAO;

    @GetMapping("/getByNH/{maNH}")
    public List<DanhMuc> getDanhMucByNhaHang(@PathVariable int maNH){
        return danhMucDAO.layDSDanhMucTheoNhaHang(maNH);
    }

    @PostMapping("/themDanhMuc")
    public void themDanhMuc(@RequestBody DanhMuc danhMuc){
         danhMucDAO.themDanhMuc(danhMuc);
    }

    @PutMapping("/{maDanhMuc}")
    public void suaDanhMuc(@PathVariable int maDanhMuc,@RequestBody DanhMuc danhMucCapNhat){
        danhMucCapNhat.setMaDanhMuc(maDanhMuc);
         danhMucDAO.themDanhMuc(danhMucCapNhat);
    }
    @DeleteMapping("/{maDanhMuc}")
    public void xoaDanhMuc(@PathVariable int maDanhMuc){
        danhMucDAO.xoaDanhMucByID(maDanhMuc);
    }
}
