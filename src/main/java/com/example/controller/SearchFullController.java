package com.example.controller;

import com.example.dao.ThongTinDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SearchFullController {

    @Autowired
    private ThongTinDAO thongTinDAO;

    @GetMapping("/search-full")
    public String showForm() {
        return "search_full";
    }

    @GetMapping("/search-full/result")
    public String searchFull(
            @RequestParam("keyword") String keyword,
            Model model
    ) {
        try {
            model.addAttribute("ds", thongTinDAO.searchFull(keyword));
        } catch (Exception e) {
            model.addAttribute("err", "Lỗi: " + e.getMessage());
        }
        model.addAttribute("keyword", keyword);

        return "search_full_result";
    }
}
