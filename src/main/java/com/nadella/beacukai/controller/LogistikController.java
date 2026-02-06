package com.nadella.beacukai.controller;

import com.nadella.beacukai.model.Logistik;
import com.nadella.beacukai.service.LogistikService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid; // UBAH INI dari javax.validation ke jakarta.validation
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/logistik")
public class LogistikController {

    private final LogistikService logistikService;

    public LogistikController(LogistikService logistikService) {
        this.logistikService = logistikService;
    }

    @GetMapping
    public String listLogistik(
            @RequestParam(value = "kode", required = false) String kode,
            Model model) {

        System.out.println("Accessing logistik list with kode: " + kode);

        List<Logistik> logistikList;
        if (kode != null && !kode.trim().isEmpty()) {
            logistikList = logistikService.searchByKode(kode);
            model.addAttribute("searchKode", kode);
            System.out.println("Found " + logistikList.size() + " items with kode: " + kode);
        } else {
            logistikList = logistikService.findAll();
            System.out.println("Found " + logistikList.size() + " total items");
        }

        model.addAttribute("logistikList", logistikList);
        return "list";
    }

    @GetMapping("/tambah")
    public String showAddForm(Model model) {
        model.addAttribute("logistik", new Logistik());
        model.addAttribute("isEdit", false);
        return "form";
    }

    @PostMapping("/tambah")
    public String addLogistik(
            @Valid @ModelAttribute("logistik") Logistik logistik,
            BindingResult result,
            @AuthenticationPrincipal UserDetails userDetails,
            Model model,
            RedirectAttributes redirectAttributes) {

        // Validasi kode unik
        if (!result.hasFieldErrors("kodeLogistikNadella")
                && logistikService.existsByKode(logistik.getKodeLogistikNadella())) {
            result.rejectValue("kodeLogistikNadella", "error.logistik",
                    "Kode Logistik sudah terdaftar");
        }

        // Validasi tanggal tidak lebih dari hari ini
        if (logistik.getTanggalPendaftaran() != null
                && logistik.getTanggalPendaftaran().isAfter(LocalDate.now())) {
            result.rejectValue("tanggalPendaftaran", "error.logistik",
                    "Tanggal tidak boleh di masa depan");
        }

        if (result.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "form";
        }

        // Set created by
        logistik.setCreatedBy(userDetails.getUsername());
        logistik.setCreatedAt(LocalDate.now());

        logistikService.save(logistik);
        redirectAttributes.addFlashAttribute("success",
                "Data logistik berhasil ditambahkan!");

        return "redirect:/logistik";
    }

    @GetMapping("/detail/{id}")
    public String viewDetail(@PathVariable String id, Model model) {
        Optional<Logistik> logistik = logistikService.findById(id);
        if (logistik.isEmpty()) {
            return "redirect:/logistik";
        }

        model.addAttribute("logistik", logistik.get());
        return "detail";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model) {
        Optional<Logistik> logistik = logistikService.findById(id);
        if (logistik.isEmpty()) {
            return "redirect:/logistik";
        }

        model.addAttribute("logistik", logistik.get());
        model.addAttribute("isEdit", true);
        return "form";
    }

    @PostMapping("/edit/{id}")
    public String updateLogistik(
            @PathVariable String id,
            @Valid @ModelAttribute("logistik") Logistik logistik,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        // Validasi tanggal
        if (logistik.getTanggalPendaftaran() != null
                && logistik.getTanggalPendaftaran().isAfter(LocalDate.now())) {
            result.rejectValue("tanggalPendaftaran", "error.logistik",
                    "Tanggal tidak boleh di masa depan");
        }

        if (result.hasErrors()) {
            model.addAttribute("isEdit", true);
            return "form";
        }

        logistik.setId(id);
        logistikService.save(logistik);

        redirectAttributes.addFlashAttribute("success",
                "Data logistik berhasil diperbarui!");

        return "redirect:/logistik";
    }

    @GetMapping("/hapus/{id}")
    public String deleteLogistik(
            @PathVariable String id,
            RedirectAttributes redirectAttributes) {

        if (logistikService.findById(id).isPresent()) {
            logistikService.deleteById(id);
            redirectAttributes.addFlashAttribute("success",
                    "Data logistik berhasil dihapus!");
        } else {
            redirectAttributes.addFlashAttribute("error",
                    "Data logistik tidak ditemukan!");
        }

        return "redirect:/logistik";
    }
}
