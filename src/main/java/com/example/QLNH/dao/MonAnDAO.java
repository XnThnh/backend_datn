package com.example.QLNH.dao;

import com.example.QLNH.model.MonAn;
import com.example.QLNH.model.NhaHang;
import com.example.QLNH.repository.DanhMucRepository;
import com.example.QLNH.repository.MonAnRepository;
import com.example.QLNH.repository.NhaHangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class MonAnDAO {

    private final String UPLOAD_DIR = "uploads/";

    @Autowired
    private DanhMucRepository danhMucRepository;
    @Autowired
    private NhaHangRepository nhaHangRepository;


    @Autowired
    private MonAnRepository monAnRepository;

    public List<MonAn> layDSMonAnTheoNhaHang(int manh){
        return monAnRepository.findByNhaHang(manh);
    }

    public List<MonAn> layDSMonAnTheoDanhMuc(int maDanhMuc){
        return monAnRepository.findByDanhMuc(maDanhMuc);
    }
    public MonAn layMonAnTheoID(int id){
        return monAnRepository.findById(id).orElseThrow();
    }

    public MonAn themMonAn(String tenMonAn, String moTa, int giaMonAn, int danhMucID, int nhaHangId, MultipartFile file) throws Exception{
        MonAn monAn = new MonAn();
        monAn.setTenMonAn(tenMonAn);
        monAn.setMoTa(moTa);
        monAn.setGiaMonAn(giaMonAn);
        monAn.setDanhMuc(danhMucRepository.findById(danhMucID).orElse(null));
        monAn.setNhaHang(nhaHangRepository.findById(nhaHangId).orElse(null));
        if(file != null && !file.isEmpty()){
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename() +"_"+ tenMonAn;
            Path path = Paths.get(UPLOAD_DIR + fileName);
            Files.write(path,file.getBytes());
            monAn.setUrlAnh(fileName);
        }
        return monAnRepository.save(monAn);
    }

    public MonAn suaMonAn(int id,String tenMonAn, String moTa, int giaMonAn, int danhMucID, int nhaHangId, MultipartFile file) throws Exception{
        MonAn monAn = monAnRepository.findById(id).orElseThrow();
        monAn.setTenMonAn(tenMonAn);
        monAn.setMoTa(moTa);
        monAn.setGiaMonAn(giaMonAn);
        monAn.setDanhMuc(danhMucRepository.findById(danhMucID).orElse(null));
        monAn.setNhaHang(nhaHangRepository.findById(nhaHangId).orElse(null));

        String oldFileName = monAn.getUrlAnh();
        if (oldFileName != null && !oldFileName.isEmpty()) {
            Path oldPath = Paths.get(UPLOAD_DIR + oldFileName);
            Files.deleteIfExists(oldPath);
        }

        if(file != null && !file.isEmpty()){
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename() +"_"+ tenMonAn;
            Path path = Paths.get(UPLOAD_DIR + fileName);
            Files.write(path,file.getBytes());
            monAn.setUrlAnh(fileName);
        }
        return monAnRepository.save(monAn);
    }

    public void xoaMonAn(int id){
        monAnRepository.deleteById(id);
    }
    public String layUrlAnh(int id){
        return monAnRepository.findById(id).get().getUrlAnh();
    }
}
