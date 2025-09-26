package com.example.QLNH.controller;

import com.example.QLNH.dao.NhaHangDAO;
import com.example.QLNH.model.NhaHang;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class NhaHangController {

    @Autowired
    private NhaHangDAO nhaHangDAO;

    @GetMapping("/nhahang/get")
    public List<NhaHang> getAllNhaHang(){
        return nhaHangDAO.getAll();
    }

    @GetMapping("/nhahang/getbyid/id")
    public NhaHang getNhaHang(@RequestParam("id") int id){
        return nhaHangDAO.layNhaHangTheoID(id);
    }

    @GetMapping("/nhahang/dangnhap")
    public ResponseEntity<NhaHang> getNhaHang(@RequestParam("firebaseuid") String firebaseuid){
        // 1. Gọi Service để tìm Nhà hàng theo Firebase UID
        Optional<NhaHang> nhaHangOptional = nhaHangDAO.getNhaHang(firebaseuid); // <-- Gọi Service với tham số đã lấy từ URL

        // 2. Xử lý kết quả Optional và trả về ResponseEntity
        if (nhaHangOptional.isPresent()) {
            // Nếu tìm thấy Nhà hàng
            NhaHang nhaHang = nhaHangOptional.get(); // Lấy object NhaHang
            // Trả về object NhaHang với status 200 OK
            return ResponseEntity.ok(nhaHang); // Hoặc ResponseEntity.status(HttpStatus.OK).body(nhaHang);
        } else {
            // Nếu không tìm thấy Nhà hàng
            // Trả về status 404 Not Found
            return ResponseEntity.notFound().build(); // Tương đương ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @PostMapping("nhahang/dang_ky_nha_hang")
    public void themNhaHang(@RequestBody NhaHang nhaHang){
        nhaHangDAO.save(nhaHang);
    }

}
