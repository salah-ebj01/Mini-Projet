package com.example.sge.controller;

import com.example.sge.model.Etudiant;
import com.example.sge.model.Module;
import com.example.sge.model.Note;
import com.example.sge.service.EtudiantService;
import com.example.sge.service.ModuleService;
import com.example.sge.service.NoteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/notes")
public class NoteWebController {

    private final NoteService noteService;
    private final EtudiantService etudiantService;
    private final ModuleService moduleService;

    public NoteWebController(NoteService noteService, EtudiantService etudiantService, ModuleService moduleService) {
        this.noteService = noteService;
        this.etudiantService = etudiantService;
        this.moduleService = moduleService;
    }

    @GetMapping("/form")
    public String form(Model model) {
        Note note = new Note();
        note.setEtudiant(new Etudiant());
        note.setModule(new Module());
        model.addAttribute("note", note);
        model.addAttribute("etudiants", etudiantService.lister());
        model.addAttribute("modules", moduleService.lister());
        return "notes/form";
    }

    @PostMapping("/form")
    public String ajouterDepuisForm(@ModelAttribute Note note, RedirectAttributes redirectAttributes) {
        Note saved = noteService.ajouterNote(note);
        Etudiant etudiant = saved.getEtudiant();
        Module module = saved.getModule();
        redirectAttributes.addFlashAttribute(
                "message",
                "Note ajoutee pour " + etudiant.getNom() + " " + etudiant.getPrenom() + " / " + module.getNom());
        return "redirect:/bulletins/" + etudiant.getId();
    }
}
