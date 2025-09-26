package com.example.QLNH.model;

import jakarta.persistence.*;

@Entity
public class MonAnTrongDonHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String trangThai;
    private int donGia;
    private int soLuong;

    @ManyToOne
    @JoinColumn(name = "id_mon_an")
    private MonAn monAn;

    @ManyToOne
    @JoinColumn(name = "ma_don_hang")
    private DonHang donHang;

    public MonAnTrongDonHang() {
    }

    public MonAnTrongDonHang(int id, String trangThai, int donGia, int soLuong, DonHang donHang, MonAn monAn) {
        this.id = id;
        this.trangThai = trangThai;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.donHang = donHang;
        this.monAn = monAn;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDonGia() {
        return donGia;
    }

    public void setDonGia(int donGia) {
        this.donGia = donGia;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public MonAn getMonAn() {
        return monAn;
    }

    public void setMonAn(MonAn monAn) {
        this.monAn = monAn;
    }

    public DonHang getDonHang() {
        return donHang;
    }

    public void setDonHang(DonHang donHang) {
        this.donHang = donHang;
    }
}
