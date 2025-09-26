package com.example.QLNH.repository;

import com.example.QLNH.model.DanhMuc;
import com.example.QLNH.model.NhanVien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DanhMucRepository extends JpaRepository<DanhMuc,Integer> {
    List<DanhMuc> findAllByNhaHang_MaNH(int maNH);
}
