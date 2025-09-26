package com.example.QLNH.repository;

import com.example.QLNH.model.NhaHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NhaHangRepository extends JpaRepository<NhaHang,Integer> {
    Optional<NhaHang> findByFirebaseUID(String firebaseUID);
}
