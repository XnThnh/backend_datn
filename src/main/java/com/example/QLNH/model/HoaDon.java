package com.example.QLNH.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class HoaDon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDateTime thoiGian;
    private double tongTien;
    private String phuongThuc;
    private String trangThai;

    @OneToOne
    @JoinColumn(name = "ma_don_hang")
    private DonHang donHang;

    @ManyToOne
    @JoinColumn(name = "ma_nhan_vien")
    private NhanVien nhanVien;

    @ManyToOne
    @JoinColumn(name = "manh")
    private NhaHang nhaHang;

    public HoaDon() {
    }

    public HoaDon(int id, double tongTien, LocalDateTime thoiGian, String phuongThuc, String trangThai, DonHang donHang, NhanVien nhanVien, NhaHang nhaHang) {
        this.id = id;
        this.tongTien = tongTien;
        this.thoiGian = thoiGian;
        this.phuongThuc = phuongThuc;
        this.trangThai = trangThai;
        this.donHang = donHang;
        this.nhanVien = nhanVien;
        this.nhaHang = nhaHang;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public NhaHang getNhaHang() {
        return nhaHang;
    }

    public void setNhaHang(NhaHang nhaHang) {
        this.nhaHang = nhaHang;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public LocalDateTime getThoiGian() {
        return thoiGian;
    }

    public void setThoiGian(LocalDateTime thoiGian) {
        this.thoiGian = thoiGian;
    }

    public double getTongTien() {
        return tongTien;
    }

    public void setTongTien(double tongTien) {
        this.tongTien = tongTien;
    }

    public String getPhuongThuc() {
        return phuongThuc;
    }

    public void setPhuongThuc(String phuongThuc) {
        this.phuongThuc = phuongThuc;
    }

    public DonHang getDonHang() {
        return donHang;
    }

    public void setDonHang(DonHang donHang) {
        this.donHang = donHang;
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }
}
