package com.example.QLNH.model;

import jakarta.persistence.*;

@Entity
@Table(name = "nhahang")
public class NhaHang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int maNH;

    private String firebaseUID;

    private String tenNH;

    private String diaChi;

    private String taiKhoan;

    private String matKhau;

    private int SDT;

    public NhaHang() {
    }

    public NhaHang(String firebaseUID, String tenNH, String diaChi, String taiKhoan, String matKhau, int SDT) {
        this.firebaseUID = firebaseUID;
        this.tenNH = tenNH;
        this.diaChi = diaChi;
        this.SDT = SDT;
        this.taiKhoan = taiKhoan;
        this.matKhau = matKhau;
    }

    public String getFirebaseUID() {
        return firebaseUID;
    }

    public void setFirebaseUID(String firebaseUID) {
        this.firebaseUID = firebaseUID;
    }

    public int getMaNH() {
        return maNH;
    }

    public void setMaNH(int maNH) {
        this.maNH = maNH;
    }

    public String getTenNH() {
        return tenNH;
    }

    public void setTenNH(String tenNH) {
        this.tenNH = tenNH;
    }

    public int getSDT() {
        return SDT;
    }

    public void setSDT(int SDT) {
        this.SDT = SDT;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getTaiKhoan() {
        return taiKhoan;
    }

    public void setTaiKhoan(String taiKhoan) {
        this.taiKhoan = taiKhoan;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }
}
