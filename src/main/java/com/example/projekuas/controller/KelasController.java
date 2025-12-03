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
import org.springframework.web.bind.annotation.RequestParam;

import com.example.projekuas.entity.Kelas;
import com.example.projekuas.entity.Siswa;
import com.example.projekuas.service.GuruService;
import com.example.projekuas.service.JurusanService;
import com.example.projekuas.service.KelasService;
import com.example.projekuas.service.SiswaService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/kelas")
public class KelasController {
    
    @Autowired
    private KelasService kelasService;
    
    @Autowired
    private GuruService guruService;
    
    @Autowired
    private JurusanService jurusanService;
    
    @Autowired
    private SiswaService siswaService;
    
    @GetMapping
    public String kelasPage(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            List<Kelas> kelasList = kelasService.getAllKelas();
            model.addAttribute("kelasList", kelasList);
            model.addAttribute("guruList", guruService.getAllGuru());
            model.addAttribute("jurusanList", jurusanService.getAllJurusan());
            return "kelas";
        }
        return "redirect:/login";
    }
    
    @GetMapping("/edit/{id}")
    public String editKelasForm(@PathVariable Long id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            Kelas kelas = kelasService.getKelasById(id);
            List<Kelas> kelasList = kelasService.getAllKelas();
            
            model.addAttribute("kelas", kelas);
            model.addAttribute("kelasList", kelasList);
            model.addAttribute("guruList", guruService.getAllGuru());
            model.addAttribute("jurusanList", jurusanService.getAllJurusan());
            model.addAttribute("isEdit", true);
            return "kelas";
        }
        return "redirect:/login";
    }
    
    @PostMapping("/add")
    public String addKelas(@ModelAttribute Kelas kelas, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            kelasService.saveKelas(kelas);
            return "redirect:/kelas";
        }
        return "redirect:/login";
    }
    
    @PostMapping("/update/{id}")
    public String updateKelas(@PathVariable Long id, @ModelAttribute Kelas kelas, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            kelas.setId(id);
            kelasService.saveKelas(kelas);
            return "redirect:/kelas";
        }
        return "redirect:/login";
    }
    
    // Method lainnya tetap sama...
    @GetMapping("/delete/{id}")
    public String deleteKelas(@PathVariable Long id, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            kelasService.deleteKelas(id);
            return "redirect:/kelas";
        }
        return "redirect:/login";
    }
    
    @GetMapping("/{kelasId}/siswa")
    public String manageSiswaKelas(@PathVariable("kelasId") Long kelasId, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            Kelas kelas = kelasService.getKelasById(kelasId);
            if (kelas == null) {
                return "redirect:/kelas";
            }
            
            List<Siswa> siswaNotInKelas = kelasService.getSiswaNotInKelas(kelasId);
            List<Siswa> semuaSiswa = siswaService.getAllSiswa();
            
            model.addAttribute("kelas", kelas);
            model.addAttribute("siswaNotInKelas", siswaNotInKelas);
            model.addAttribute("semuaSiswa", semuaSiswa);
            
            return "kelas-siswa";
        }
        return "redirect:/login";
    }
    
    @PostMapping("/{kelasId}/siswa/add")
    public String addSiswaToKelas(@PathVariable("kelasId") Long kelasId, 
                                @RequestParam("siswaId") Long siswaId, 
                                HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            try {
                List<Kelas> semuaKelas = kelasService.getAllKelas();
                Siswa siswa = siswaService.getSiswaById(siswaId);
                
                for (Kelas k : semuaKelas) {
                    if (k.getDaftarSiswa().contains(siswa)) {
                        return "redirect:/error";
                    }
                }
                
                kelasService.addSiswaToKelas(kelasId, siswaId);
                return "redirect:/kelas/" + kelasId + "/siswa";
                
            } catch (Exception e) {
                return "redirect:/error";
            }
        }
        return "redirect:/login";
    }
    
    @GetMapping("/{kelasId}/siswa/remove/{siswaId}")
    public String removeSiswaFromKelas(@PathVariable("kelasId") Long kelasId, 
                                      @PathVariable("siswaId") Long siswaId, 
                                      HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            kelasService.removeSiswaFromKelas(kelasId, siswaId);
            return "redirect:/kelas/" + kelasId + "/siswa";
        }
        return "redirect:/login";
    }
    
    @GetMapping("/detail/{id}")
    public String kelasDetail(@PathVariable Long id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            Kelas kelas = kelasService.getKelasById(id);
            model.addAttribute("kelas", kelas);
            return "kelas-detail";
        }
        return "redirect:/login";
    }
}