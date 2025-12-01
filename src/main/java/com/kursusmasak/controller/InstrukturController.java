// src/main/java/com/kursusmasak/controller/InstrukturController.java
package com.kursusmasak.controller;

import com.kursusmasak.model.Instruktur;
import com.kursusmasak.repository.InstrukturRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/instruktur")
public class InstrukturController {
    
    @Autowired
    private InstrukturRepository instrukturRepository;
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("instrukturs", instrukturRepository.findAll());
        return "instruktur-list";
    }
    
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("instruktur", new Instruktur());
        return "instruktur-form";
    }
    
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Instruktur instruktur = instrukturRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid instruktur Id:" + id));
        model.addAttribute("instruktur", instruktur);
        return "instruktur-form";
    }
    
    @PostMapping("/save")
    public String save(@ModelAttribute Instruktur instruktur) {
        instrukturRepository.save(instruktur);
        return "redirect:/instruktur";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        instrukturRepository.deleteById(id);
        return "redirect:/instruktur";
    }
}