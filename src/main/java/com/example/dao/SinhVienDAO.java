package com.example.dao;

import com.example.model.SinhVien;
import com.example.util.DBUtil;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository
public class SinhVienDAO {

    public void insert(SinhVien sv) throws Exception {
        String sql = "INSERT INTO SINHVIEN VALUES (?, ?, ?, ?, ?)";

        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, sv.getSoCMND());
        ps.setString(2, sv.getHoTen());
        ps.setString(3, sv.getEmail());
        ps.setString(4, sv.getSoDT());
        ps.setString(5, sv.getDiaChi());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<SinhVien> searchBasic(String keyword) throws Exception {
        Connection conn = DBUtil.getConnection();
        String sql = "SELECT * FROM SINHVIEN WHERE SoCMND LIKE ? OR HoTen LIKE ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();
        List<SinhVien> list = new ArrayList<>();

        while (rs.next()) {
            SinhVien sv = new SinhVien();
            sv.setSoCMND(rs.getString("SoCMND"));
            sv.setHoTen(rs.getString("HoTen"));
            sv.setEmail(rs.getString("Email"));
            sv.setSoDT(rs.getString("SoDT"));
            sv.setDiaChi(rs.getString("DiaChi"));
            list.add(sv);
        }
        return list;
    }
}

