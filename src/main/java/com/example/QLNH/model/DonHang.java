package com.example.QLNH.model;

import jakarta.persistence.*;

@Entity
public class DonHang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int maDonHang;

    @ManyToOne
    @JoinColumn(name = "ma_ban")
    private Ban ban;

    @ManyToOne
    @JoinColumn(name="manv")
    private NhanVien nhanVien;

    private String trangThai;

    @ManyToOne
    @JoinColumn(name="manh")
    private NhaHang nhaHang;

    public DonHang() {
    }

    public DonHang(int maDonHang, Ban ban, NhanVien nhanVien, String trangThai, NhaHang nhaHang) {
        this.maDonHang = maDonHang;
        this.ban = ban;
        this.nhanVien = nhanVien;
        this.trangThai = trangThai;
        this.nhaHang = nhaHang;
    }

    public int getMaDonHang() {
        return maDonHang;
    }

    public void setMaDonHang(int maDonHang) {
        this.maDonHang = maDonHang;
    }

    public Ban getBan() {
        return ban;
    }

    public void setBan(Ban ban) {
        this.ban = ban;
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public NhaHang getNhaHang() {
        return nhaHang;
    }

    public void setNhaHang(NhaHang nhaHang) {
        this.nhaHang = nhaHang;
    }
}
