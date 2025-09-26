package com.example.QLNH.dao;
import com.example.QLNH.model.NhanVien;
import com.example.QLNH.repository.NhanVienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NhanVienDao {

    @Autowired
    private NhanVienRepository nhanVienRepository;
    public NhanVien dangNhap(String fireBaseUID){
        return nhanVienRepository.findByFirebaseUID(fireBaseUID);
    }
    public List<NhanVien> getDanhSachNhanVienByMaNH(int manh) {
        return nhanVienRepository.findAllByNhaHang_MaNH(manh);
    }
    public Optional<NhanVien> findById(int maNV) {
        return nhanVienRepository.findById(maNV);
    }

    public NhanVien saveNhanVien(NhanVien nhanVien) {
        return nhanVienRepository.save(nhanVien);
    }

    public void deleteNhanVien(int maNV) {
        nhanVienRepository.deleteById(maNV);
    }
}
