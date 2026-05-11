package com.example.sge.controller;

import com.example.sge.dto.BulletinDTO;
import com.example.sge.model.Etudiant;
import com.example.sge.service.EtudiantService;
import com.example.sge.service.NoteService;
import java.time.Year;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bulletins")
public class BulletinController {

    private final EtudiantService etudiantService;
    private final NoteService noteService;

    public BulletinController(EtudiantService etudiantService, NoteService noteService) {
        this.etudiantService = etudiantService;
        this.noteService = noteService;
    }

    @GetMapping
    public String liste(Model model) {
        List<BulletinDTO> bulletins = etudiantService.lister().stream()
                .map(noteService::construireBulletin)
                .toList();
        model.addAttribute("bulletins", bulletins);
        return "bulletins/liste";
    }

    @GetMapping("/{etudiantId}")
    public String detail(@PathVariable Long etudiantId, Model model) {
        Etudiant etudiant = etudiantService.chercher(etudiantId);
        model.addAttribute("bulletin", noteService.construireBulletin(etudiant));
        model.addAttribute("anneeUniversitaire", Year.now().getValue() + " - " + Year.now().plusYears(1).getValue());
        return "bulletins/detail";
    }
}
