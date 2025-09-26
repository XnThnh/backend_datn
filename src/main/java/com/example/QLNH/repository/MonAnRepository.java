package com.example.QLNH.repository;

import com.example.QLNH.model.MonAn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MonAnRepository extends JpaRepository<MonAn,Integer> {
    @Query(value = "SELECT * FROM monan WHERE manh = ?", nativeQuery = true)
    List<MonAn> findByNhaHang(int nhaHangId);
    @Query(value = "SELECT * FROM monan WHERE ma_danh_muc = ?", nativeQuery = true)
    List<MonAn> findByDanhMuc(int maDanhMuc);
}
