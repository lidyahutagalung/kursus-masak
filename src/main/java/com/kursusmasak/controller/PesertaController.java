package com.kursusmasak.controller;

import com.kursusmasak.model.Peserta;
import com.kursusmasak.repository.PesertaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/peserta")
public class PesertaController {
    
    @Autowired
    private PesertaRepository pesertaRepository;
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("pesertas", pesertaRepository.findAll());
        return "peserta-list";
    }
    
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("peserta", new Peserta());
        return "peserta-form";
    }
    
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Peserta peserta = pesertaRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid peserta Id:" + id));
        model.addAttribute("peserta", peserta);
        return "peserta-form";
    }
    
    @PostMapping("/save")
    public String save(@ModelAttribute Peserta peserta) {
        pesertaRepository.save(peserta);
        return "redirect:/peserta";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        pesertaRepository.deleteById(id);
        return "redirect:/peserta";
    }
}