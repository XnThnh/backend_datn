package com.example.QLNH.model;

import jakarta.persistence.*;

@Entity
@Table(name="danh_muc")
public class DanhMuc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int maDanhMuc;
    private String tenDanhMuc;
    @ManyToOne
    @JoinColumn(name="manh")
    private NhaHang nhaHang;

    public DanhMuc() {
    }

    public DanhMuc(int maDanhMuc, String tenDanhMuc, NhaHang nhaHang) {
        this.maDanhMuc = maDanhMuc;
        this.tenDanhMuc = tenDanhMuc;
        this.nhaHang = nhaHang;
    }

    public int getMaDanhMuc() {
        return maDanhMuc;
    }

    public void setMaDanhMuc(int maDanhMuc) {
        this.maDanhMuc = maDanhMuc;
    }

    public String getTenDanhMuc() {
        return tenDanhMuc;
    }

    public void setTenDanhMuc(String tenDanhMuc) {
        this.tenDanhMuc = tenDanhMuc;
    }

    public NhaHang getNhaHang() {
        return nhaHang;
    }

    public void setNhaHang(NhaHang nhaHang) {
        this.nhaHang = nhaHang;
    }
}
