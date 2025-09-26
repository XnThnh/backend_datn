package com.example.QLNH.repository;

import com.example.QLNH.model.NhanVien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NhanVienRepository extends JpaRepository<NhanVien,Integer> {
    List<NhanVien> findAllByNhaHang_MaNH(int maNH);
    NhanVien findByFirebaseUID(String firebaseUID);
}
