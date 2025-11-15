package com.example.controller;

import com.example.dao.SinhVienDAO;
import com.example.dao.TotNghiepDAO;
import com.example.dao.TruongDAO;
import com.example.dao.NganhDAO;

import com.example.model.SinhVien;
import com.example.model.TotNghiep;
import com.example.model.Truong;
import com.example.model.Nganh;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

import java.sql.Date;

@Controller
@RequestMapping("/sinhvien")
public class SinhVienController {

    @Autowired
    private SinhVienDAO sinhVienDAO;

    @Autowired
    private TotNghiepDAO totNghiepDAO;

    @Autowired
    private TruongDAO truongDAO;

    @Autowired
    private NganhDAO nganhDAO;

    @GetMapping("/new")
    public String showForm(Model model) {

        // Load combobox
        model.addAttribute("dsTruong", truongDAO.findAll());
        model.addAttribute("dsNganh", nganhDAO.findAll());

        return "form_sinhvien";
    }

    @PostMapping("/save")
    public String save(HttpServletRequest req, Model model) {
        try {
            // Lấy giá trị
            String cmnd = req.getParameter("soCMND");
            String hoTen = req.getParameter("hoTen");
            String email = req.getParameter("email");
            String soDT = req.getParameter("soDT");
            String diaChi = req.getParameter("diaChi");

            String maTruong = req.getParameter("maTruong");
            String maNganh  = req.getParameter("maNganh");
            String heTN     = req.getParameter("heTN");
            String ngayTNStr = req.getParameter("ngayTN");
            String loaiTN   = req.getParameter("loaiTN");


            if (cmnd == null || cmnd.isEmpty() ||
                    maTruong == null || maTruong.isEmpty() ||
                    maNganh == null || maNganh.isEmpty()) {

                model.addAttribute("err", "Số CMND, Trường và Ngành là bắt buộc nhập.");
                model.addAttribute("dsTruong", truongDAO.findAll());
                model.addAttribute("dsNganh", nganhDAO.findAll());
                return "form_sinhvien";
            }

            if (ngayTNStr == null || ngayTNStr.isEmpty()) {
                model.addAttribute("err", "Ngày tốt nghiệp bắt buộc nhập.");
                model.addAttribute("dsTruong", truongDAO.findAll());
                model.addAttribute("dsNganh", nganhDAO.findAll());
                return "form_sinhvien";
            }

            Date ngayTN = Date.valueOf(ngayTNStr);

            Date today = new Date(System.currentTimeMillis());
            if (ngayTN.after(today)) {
                model.addAttribute("err", "Ngày tốt nghiệp không được lớn hơn ngày hiện tại.");
                model.addAttribute("dsTruong", truongDAO.findAll());
                model.addAttribute("dsNganh", nganhDAO.findAll());
                return "form_sinhvien";
            }

            SinhVien sv = new SinhVien();
            sv.setSoCMND(cmnd);
            sv.setHoTen(hoTen);
            sv.setEmail(email);
            sv.setSoDT(soDT);
            sv.setDiaChi(diaChi);
            sinhVienDAO.insert(sv);

            TotNghiep tn = new TotNghiep();
            tn.setSoCMND(cmnd);
            tn.setMaTruong(maTruong);
            tn.setMaNganh(maNganh);
            tn.setHeTN(heTN);
            tn.setNgayTN(ngayTN);
            tn.setLoaiTN(loaiTN);
            totNghiepDAO.insert(tn);

            return "success";

        } catch (Exception e) {

            model.addAttribute("err", "Lỗi lưu dữ liệu: " + e.getMessage());

            model.addAttribute("dsTruong", truongDAO.findAll());
            model.addAttribute("dsNganh", nganhDAO.findAll());

            return "form_sinhvien";
        }
    }

}
