package com.example.dao;

import com.example.model.Nganh;
import com.example.util.DBUtil;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class NganhDAO {

    public List<Nganh> findAll() {
        List<Nganh> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM NGANH";
            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Nganh n = new Nganh();
                n.setMaNganh(rs.getString("MaNganh"));
                n.setTenNganh(rs.getString("TenNganh"));
                n.setLoaiNganh(rs.getString("LoaiNganh"));
                list.add(n);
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
