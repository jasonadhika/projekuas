package com.example.projekuas.controller;

import com.example.projekuas.entity.Guru;
import com.example.projekuas.service.GuruService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/guru")
public class GuruController {
    
    @Autowired
    private GuruService guruService;
    
    @GetMapping
    public String guruPage(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            List<Guru> guruList = guruService.getAllGuru();
            model.addAttribute("guruList", guruList);
            return "guru";
        }
        return "redirect:/login";
    }
    
    @GetMapping("/edit/{id}")
    public String editGuruForm(@PathVariable Long id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            Guru guru = guruService.getGuruById(id);
            List<Guru> guruList = guruService.getAllGuru();
            
            model.addAttribute("guru", guru);
            model.addAttribute("guruList", guruList);
            model.addAttribute("isEdit", true);
            return "guru";
        }
        return "redirect:/login";
    }
    
    @PostMapping("/add")
    public String addGuru(@ModelAttribute Guru guru, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            guruService.saveGuru(guru);
            return "redirect:/guru";
        }
        return "redirect:/login";
    }
    
    @PostMapping("/update/{id}")
    public String updateGuru(@PathVariable Long id, @ModelAttribute Guru guru, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            guru.setId(id);
            guruService.saveGuru(guru);
            return "redirect:/guru";
        }
        return "redirect:/login";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteGuru(@PathVariable Long id, HttpServletRequest request) {
        try {
            if (request.getSession().getAttribute("admin") != null) {
                guruService.deleteGuru(id);
                return "redirect:/guru";
            }
            return "redirect:/login";
        } catch (Exception e) {
            return "redirect:/error";
        }
    }
}