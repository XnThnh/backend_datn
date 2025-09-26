package com.example.QLNH.dao;

import com.example.QLNH.model.DanhMuc;
import com.example.QLNH.model.NhaHang;
import com.example.QLNH.repository.DanhMucRepository;
import com.example.QLNH.repository.NhaHangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DanhMucDAO {

    @Autowired
    private DanhMucRepository danhMucRepository;

    public List<DanhMuc> layDSDanhMucTheoNhaHang(int maNH){
        return danhMucRepository.findAllByNhaHang_MaNH(maNH);
    }
    public void themDanhMuc(DanhMuc danhMuc){
         danhMucRepository.save(danhMuc);
    }
    public DanhMuc suaDanhMuc(DanhMuc danhMuc){
        return danhMucRepository.save(danhMuc);
    }
    public void xoaDanhMucByID(int id){
         danhMucRepository.deleteById(id);
    }
}
