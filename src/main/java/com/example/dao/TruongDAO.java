package com.example.dao;

import com.example.model.Truong;
import com.example.util.DBUtil;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TruongDAO {

    public List<Truong> findAll() {
        List<Truong> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM TRUONG";
            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Truong t = new Truong();
                t.setMaTruong(rs.getString("MaTruong"));
                t.setTenTruong(rs.getString("TenTruong"));
                t.setDiaChi(rs.getString("DiaChi"));
                t.setSoDT(rs.getString("SoDT"));
                list.add(t);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}
