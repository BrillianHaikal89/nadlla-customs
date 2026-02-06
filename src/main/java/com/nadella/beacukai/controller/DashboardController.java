package com.nadella.beacukai.controller;

import com.nadella.beacukai.service.LogistikService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    
    private final LogistikService logistikService;
    
    public DashboardController(LogistikService logistikService) {
        this.logistikService = logistikService;
    }
    
    
    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        model.addAttribute("username", userDetails.getUsername());
        
        // Hitung statistik dari database
        model.addAttribute("totalImpor", logistikService.countByJenis("Impor"));
        model.addAttribute("totalEkspor", logistikService.countByJenis("Ekspor"));
        model.addAttribute("totalLogistik", logistikService.countAll());
        model.addAttribute("jalurHijau", logistikService.countByJalur("Hijau"));
        model.addAttribute("jalurKuning", logistikService.countByJalur("Kuning"));
        model.addAttribute("jalurMerah", logistikService.countByJalur("Merah"));
        
        return "dashboard";
    }

    // DashboardController.java - tambahkan method ini
    @GetMapping("/logistik/redirect")
    public String redirectToLogistik() {
    return "redirect:/logistik";
    }
}