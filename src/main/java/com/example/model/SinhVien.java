package com.example.model;

public class SinhVien {
    private String soCMND;
    private String hoTen;
    private String email;
    private String soDT;
    private String diaChi;

    public SinhVien() {
    }

    public SinhVien(String soCMND, String hoTen, String email, String soDT, String diaChi) {
        this.soCMND = soCMND;
        this.hoTen = hoTen;
        this.email = email;
        this.soDT = soDT;
        this.diaChi = diaChi;
    }

    public String getSoCMND() {
        return soCMND;
    }

    public String getHoTen() {
        return hoTen;
    }
    public String getEmail() {
        return email;
    }
    public String getSoDT() {
        return soDT;
    }

    public String getDiaChi() {
        return diaChi;
    }
    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }
    public void setSoDT(String soDT) {
        this.soDT = soDT;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public void setSoCMND(String soCMND) {
        this.soCMND = soCMND;
    }
}
