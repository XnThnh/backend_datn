package com.example.QLNH.controller;

import com.example.QLNH.dao.MonAnDAO;
import com.example.QLNH.model.MonAn;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

@RestController
@RequestMapping("/monan")
@CrossOrigin("*")
public class MonAnController {

    @Autowired
    private MonAnDAO monAnDAO;

    @GetMapping("/laydstheonh/{manh}")
    public List<MonAn> layDSMonAnTheoNhaHang(@PathVariable int manh){
        return monAnDAO.layDSMonAnTheoNhaHang(manh);
    }

    @GetMapping("/laydstheodm/{madanhmuc}")
    public List<MonAn> layDSMonAnTheoDanhMuc(@PathVariable int madanhmuc){
        return monAnDAO.layDSMonAnTheoDanhMuc(madanhmuc);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public MonAn themMonAn(@RequestParam String tenMon,
                           @RequestParam String moTa,
                           @RequestParam int gia,
                           @RequestParam int danhMucId,
                           @RequestParam int nhaHangId,
                           @RequestPart(required = false) MultipartFile file){
        try{
            MonAn monAn = monAnDAO.themMonAn(tenMon,moTa,gia,danhMucId,nhaHangId,file);
            if(monAn != null) return monAn;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }
    @PutMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public MonAn suaMonAn(@RequestParam int id,
                          @RequestParam String tenMon,
                          @RequestParam String moTa,
                          @RequestParam int gia,
                          @RequestParam int danhMucId,
                          @RequestParam int nhaHangId,
                          @RequestPart(required = false) MultipartFile file){
        try{
            MonAn monAn = monAnDAO.suaMonAn(id,tenMon,moTa,gia,danhMucId,nhaHangId,file);
            if(monAn != null) return monAn;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }
    @DeleteMapping("/{id}")
    public void xoaMonAn(@PathVariable int id) {
        String urlAnh = monAnDAO.layUrlAnh(id);
        File file = new File("uploads/" + urlAnh);
        monAnDAO.xoaMonAn(id);
        if(file != null) file.delete();
    }
}
