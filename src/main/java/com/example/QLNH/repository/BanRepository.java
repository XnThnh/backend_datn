package com.example.QLNH.repository;

import com.example.QLNH.model.Ban;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BanRepository extends JpaRepository<Ban,Integer> {
    List<Ban> findAllByNhaHang_MaNH(int maNH);
}
