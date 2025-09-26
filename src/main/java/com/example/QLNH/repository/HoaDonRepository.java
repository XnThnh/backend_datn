package com.example.QLNH.repository;

import com.example.QLNH.model.HoaDon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Map;

public interface HoaDonRepository extends JpaRepository<HoaDon,Integer> {
    @Query("SELECT new map(n.tenNV as tenNhanVien, SUM(hd.tongTien) as tongDoanhThu) " +
            "FROM HoaDon hd " +
            "JOIN hd.nhanVien n " +
            "GROUP BY n.id")
    List<Map<String, Object>> thongKeDoanhThuNhanVien();
    List<HoaDon> findAllByNhanVien_MaNV(int maNV);  // Lấy theo mã nhân viên
    List<HoaDon> findAllByNhaHang_MaNH(int maNH);    // Lấy theo mã nhà hàng
}
