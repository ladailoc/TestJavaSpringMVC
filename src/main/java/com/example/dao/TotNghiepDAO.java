package com.example.dao;

import com.example.model.TotNghiep;
import com.example.util.DBUtil;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;

@Repository
public class TotNghiepDAO {

    public void insert(TotNghiep tn) {
        try {
            String sql = "INSERT INTO TOT_NGHIEP " +
                    "(SoCMND, MaTruong, MaNganh, HeTN, NgayTN, LoaiTN) VALUES (?, ?, ?, ?, ?, ?)";

            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, tn.getSoCMND());
            ps.setString(2, tn.getMaTruong());
            ps.setString(3, tn.getMaNganh());
            ps.setString(4, tn.getHeTN());
            ps.setDate(5, tn.getNgayTN());
            ps.setString(6, tn.getLoaiTN());

            ps.executeUpdate();

            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
