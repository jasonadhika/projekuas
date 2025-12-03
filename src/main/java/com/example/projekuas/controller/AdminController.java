package com.example.projekuas.controller;

import com.example.projekuas.entity.Admin;
import com.example.projekuas.service.AdminService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private AdminService adminService;
    
    @GetMapping
    public String adminPage(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            List<Admin> adminList = adminService.getAllAdmin();
            model.addAttribute("adminList", adminList);
            model.addAttribute("admin", new Admin()); // Tambahkan objek admin baru untuk form
            model.addAttribute("isEdit", false); // Tandai sebagai form tambah
            return "admin";
        }
        return "redirect:/login";
    }
    
    @GetMapping("/edit/{id}")
    public String editAdminForm(@PathVariable Long id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            Admin admin = adminService.getAdminById(id);
            List<Admin> adminList = adminService.getAllAdmin();
            model.addAttribute("adminList", adminList);
            model.addAttribute("admin", admin);
            model.addAttribute("isEdit", true);
            return "admin";
        }
        return "redirect:/login";
    }
    
    @PostMapping("/add")
    public String addAdmin(@ModelAttribute Admin admin, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            adminService.saveAdmin(admin);
            return "redirect:/admin";
        }
        return "redirect:/login";
    }
    
    @PostMapping("/update/{id}")
    public String updateAdmin(@PathVariable Long id, @ModelAttribute Admin admin, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            admin.setId(id);
            adminService.saveAdmin(admin);
            return "redirect:/admin";
        }
        return "redirect:/login";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteAdmin(@PathVariable Long id, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            adminService.deleteAdmin(id);
            return "redirect:/admin";
        }
        return "redirect:/login";
    }
}