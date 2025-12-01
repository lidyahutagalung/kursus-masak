package com.kursusmasak.controller;

import com.kursusmasak.model.Pembayaran;
import com.kursusmasak.model.PembayaranForm;
import com.kursusmasak.repository.PembayaranRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/pembayaran")
public class PembayaranController {

    @Autowired
    private PembayaranRepository pembayaranRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("pembayarans", pembayaranRepository.findAll());
        return "pembayaran-list";
    }

    @GetMapping("/new")
    public String newForm(@RequestParam(value = "type", required = false, defaultValue = "CASH") String type,
                          Model model) {
        PembayaranForm form = new PembayaranForm();
        form.setTipe(type.toUpperCase());
        model.addAttribute("pembayaranForm", form);
        model.addAttribute("tipeOptions", List.of("CASH", "TRANSFER"));
        return "pembayaran-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Pembayaran pembayaran = pembayaranRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid pembayaran Id:" + id));
        PembayaranForm form = PembayaranForm.fromEntity(pembayaran);
        model.addAttribute("pembayaranForm", form);
        model.addAttribute("tipeOptions", List.of("CASH", "TRANSFER"));
        return "pembayaran-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("pembayaranForm") PembayaranForm form) {
        Pembayaran pembayaran;
        if (form.getId() != null) {
            pembayaran = pembayaranRepository.findById(form.getId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid pembayaran Id:" + form.getId()));
            // Tidak mengubah tipe saat edit; pertahankan instance yang ada.
            form.applyToEntity(pembayaran);
        } else {
            pembayaran = form.toEntity();
        }
        pembayaranRepository.save(pembayaran);
        return "redirect:/pembayaran";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        pembayaranRepository.deleteById(id);
        return "redirect:/pembayaran";
    }
}
