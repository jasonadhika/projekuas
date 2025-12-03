package com.example.projekuas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.projekuas.entity.Siswa;
import com.example.projekuas.service.SiswaService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/siswa")
public class SiswaController {
    
    @Autowired
    private SiswaService siswaService;
    
    @GetMapping
    public String siswaPage(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            List<Siswa> siswaList = siswaService.getAllSiswa();
            model.addAttribute("siswaList", siswaList);
            return "siswa";
        }
        return "redirect:/login";
    }
    
    @GetMapping("/edit/{id}")
    public String editSiswaForm(@PathVariable Long id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            Siswa siswa = siswaService.getSiswaById(id);
            List<Siswa> siswaList = siswaService.getAllSiswa();
            
            model.addAttribute("siswa", siswa);
            model.addAttribute("siswaList", siswaList);
            model.addAttribute("isEdit", true);
            return "siswa";
        }
        return "redirect:/login";
    }
    
    @PostMapping("/add")
    public String addSiswa(@ModelAttribute Siswa siswa, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            siswaService.saveSiswa(siswa);
            return "redirect:/siswa";
        }
        return "redirect:/login";
    }
    
    @PostMapping("/update/{id}")
    public String updateSiswa(@PathVariable Long id, @ModelAttribute Siswa siswa, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            siswa.setId(id);
            siswaService.saveSiswa(siswa);
            return "redirect:/siswa";
        }
        return "redirect:/login";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteSiswa(@PathVariable Long id, HttpServletRequest request) {
        try {
            if (request.getSession().getAttribute("admin") != null) {
                siswaService.deleteSiswa(id);
                return "redirect:/siswa";
            }
            return "redirect:/login";
        } catch (Exception e) {
            return "redirect:/error";
        }
    }
}