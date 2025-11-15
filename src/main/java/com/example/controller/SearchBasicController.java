package com.example.controller;

import com.example.dao.SinhVienDAO;
import com.example.model.SinhVien;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/search-basic")
public class SearchBasicController {

    @Autowired
    private SinhVienDAO sinhVienDAO;

    @GetMapping("")
    public String showForm() {
        return "search_basic";
    }

    @GetMapping("/result")
    public String doSearch(@RequestParam("keyword") String keyword,
                           Model model) {
        try {
            List<SinhVien> ds = sinhVienDAO.searchBasic(keyword);
            model.addAttribute("ds", ds);
        } catch (Exception e) {
            model.addAttribute("err", e.getMessage());
        }
        return "search_basic_result";
    }
}