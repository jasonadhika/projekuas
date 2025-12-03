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

import com.example.projekuas.entity.IPA;
import com.example.projekuas.entity.IPS;
import com.example.projekuas.entity.Jurusan;
import com.example.projekuas.service.JurusanService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/jurusan")
public class JurusanController {
    
    @Autowired
    private JurusanService jurusanService;
    
    @GetMapping
    public String jurusanPage(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            List<Jurusan> jurusanList = jurusanService.getAllJurusan();
            model.addAttribute("jurusanList", jurusanList);
            return "jurusan";
        }
        return "redirect:/login";
    }
    
    @GetMapping("/ipa")
    public String ipaForm(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            model.addAttribute("ipa", new IPA());
            model.addAttribute("isEdit", false);
            return "ipa-form";
        }
        return "redirect:/login";
    }
    
    @GetMapping("/ips")
    public String ipsForm(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            model.addAttribute("ips", new IPS());
            model.addAttribute("isEdit", false);
            return "ips-form";
        }
        return "redirect:/login";
    }
    
    @PostMapping("/ipa/add")
    public String addIPA(@ModelAttribute IPA ipa, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            jurusanService.saveJurusan(ipa);
            return "redirect:/jurusan";
        }
        return "redirect:/login";
    }
    
    @PostMapping("/ips/add")
    public String addIPS(@ModelAttribute IPS ips, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            jurusanService.saveJurusan(ips);
            return "redirect:/jurusan";
        }
        return "redirect:/login";
    }
    
    @GetMapping("/edit/{id}")
    public String editJurusanForm(@PathVariable Long id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            Jurusan jurusan = jurusanService.getJurusanById(id);
            model.addAttribute("isEdit", true);
            
            if (jurusan instanceof IPA ipa) {
                model.addAttribute("ipa", ipa);
                return "ipa-form";
            } else if (jurusan instanceof IPS ips) {
                model.addAttribute("ips", ips);
                return "ips-form";
            }
        }
        return "redirect:/login";
    }

    @PostMapping("/ipa/update/{id}")
    public String updateIPA(@PathVariable Long id, @ModelAttribute IPA ipa, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            ipa.setId(id);
            jurusanService.saveJurusan(ipa);
            return "redirect:/jurusan";
        }
        return "redirect:/login";
    }

    @PostMapping("/ips/update/{id}")
    public String updateIPS(@PathVariable Long id, @ModelAttribute IPS ips, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            ips.setId(id);
            jurusanService.saveJurusan(ips);
            return "redirect:/jurusan";
        }
        return "redirect:/login";
    }

    @GetMapping("/delete/{id}")
    public String deleteJurusan(@PathVariable Long id, HttpServletRequest request) {
        try {
            if (request.getSession().getAttribute("admin") != null) {
                jurusanService.deleteJurusan(id);
                return "redirect:/jurusan";
            }
            return "redirect:/login";
        } catch (Exception e) {
            return "redirect:/error";
        }
    } 
}