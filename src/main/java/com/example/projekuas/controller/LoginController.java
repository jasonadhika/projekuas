package com.example.projekuas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.projekuas.service.AdminService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
    
    @Autowired
    private AdminService adminService;
    
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
    
    @PostMapping("/validateLogin")
    public String validateLogin(@RequestParam String username, 
                               @RequestParam String password, 
                               HttpServletRequest request, 
                               Model model) {
        boolean isValid = adminService.login(username, password);
        
        if (isValid) {
            HttpSession session = request.getSession();
            session.setAttribute("admin", username);
            return "redirect:/dashboard";
        } else {
            model.addAttribute("error", "Username atau password salah!");
            return "login";
        }
    }
    
    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession();
        session.invalidate();
        return "redirect:/login";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(HttpServletRequest request) {
        if (request.getSession().getAttribute("admin") != null) {
            return "dashboard";
        }
        return "redirect:/login";
    }
}