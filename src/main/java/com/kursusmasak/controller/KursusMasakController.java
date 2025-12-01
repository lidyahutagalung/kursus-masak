package com.kursusmasak.controller;

import com.kursusmasak.model.KursusMasak;
import com.kursusmasak.repository.KursusMasakRepository;
import com.kursusmasak.repository.InstrukturRepository;
import com.kursusmasak.repository.PesertaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/kursus")
public class KursusMasakController {
    
    @Autowired
    private KursusMasakRepository kursusMasakRepository;
    
    @Autowired
    private InstrukturRepository instrukturRepository;
    
    @Autowired
    private PesertaRepository pesertaRepository;
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("kursuses", kursusMasakRepository.findAll());
        return "kursus-list";
    }
    
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("kursus", new KursusMasak());
        model.addAttribute("instrukturs", instrukturRepository.findAll());
        model.addAttribute("pesertas", pesertaRepository.findAll());
        return "kursus-form";
    }
    
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        KursusMasak kursus = kursusMasakRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid kursus Id:" + id));
        model.addAttribute("kursus", kursus);
        model.addAttribute("instrukturs", instrukturRepository.findAll());
        model.addAttribute("pesertas", pesertaRepository.findAll());
        return "kursus-form";
    }
    
    @PostMapping("/save")
    public String save(@ModelAttribute KursusMasak kursus) {
        kursusMasakRepository.save(kursus);
        return "redirect:/kursus";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        kursusMasakRepository.deleteById(id);
        return "redirect:/kursus";
    }
}