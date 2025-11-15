package com.example.dao;

import com.example.util.DBUtil;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ThongTinDAO {

    public List<Map<String, Object>> searchFull(String keyword) throws Exception {
        String sql =
                "SELECT sv.SoCMND, HoTen, " +
                        "       tn.MaNganh AS NganhTN, tn.MaTruong, " +
                        "       cv.MaNganh AS NganhCT, " +
                        "       cv.TenCongTy, cv.ThoiGianLamViec " +
                        "FROM SINHVIEN sv " +
                        "JOIN TOT_NGHIEP tn ON sv.SoCMND = tn.SoCMND " +
                        "JOIN CONG_VIEC cv ON sv.SoCMND = cv.SoCMND " +
                        "WHERE sv.SoCMND LIKE ? OR HoTen LIKE ?";


        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();
        List<Map<String, Object>> list = new ArrayList<>();

        while (rs.next()) {
            Map<String, Object> row = new HashMap<>();
            row.put("SoCMND", rs.getString("SoCMND"));
            row.put("HoTen", rs.getString("HoTen"));
            row.put("MaNganhTN", rs.getString("NganhTN"));
            row.put("MaTruong", rs.getString("MaTruong"));
            row.put("MaNganhCT", rs.getString("NganhCT"));
            row.put("TenCongTy", rs.getString("TenCongTy"));
            row.put("ThoiGianLamViec", rs.getString("ThoiGianLamViec"));
            list.add(row);
        }
        return list;
    }
}
