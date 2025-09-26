package com.example.QLNH.repository;

import com.example.QLNH.model.MonAnTrongDonHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public interface MonAnTrongDonHangRepository extends JpaRepository<MonAnTrongDonHang,Integer> {
    @Query("SELECT new map(m.tenMonAn as tenMonAn, SUM(mtdh.soLuong) as tongSoLuong) " +
            "FROM MonAnTrongDonHang mtdh " +
            "JOIN mtdh.monAn m " +
            "GROUP BY m.id")
    List<Map<String, Object>> thongKeMonAnBanChay();
    List<MonAnTrongDonHang> findByDonHang_MaDonHang(int maDonHang);

}
