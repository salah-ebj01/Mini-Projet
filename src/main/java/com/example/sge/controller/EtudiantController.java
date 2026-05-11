package com.example.sge.controller;

import com.example.sge.model.Etudiant;
import com.example.sge.service.EtudiantService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    private final EtudiantService etudiantService;

    public EtudiantController(EtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }

    @GetMapping
    public List<Etudiant> lister() {
        return etudiantService.lister();
    }

    @GetMapping("/{id}")
    public Etudiant chercher(@PathVariable Long id) {
        return etudiantService.chercher(id);
    }

    @GetMapping("/filiere/{filiereId}")
    public List<Etudiant> listerParFiliere(@PathVariable Long filiereId) {
        return etudiantService.listerParFiliere(filiereId);
    }

    @PostMapping
    public ResponseEntity<Etudiant> ajouter(@Valid @RequestBody Etudiant etudiant) {
        return ResponseEntity.status(HttpStatus.CREATED).body(etudiantService.ajouter(etudiant));
    }

    @PutMapping("/{id}")
    public Etudiant modifier(@PathVariable Long id, @Valid @RequestBody Etudiant etudiant) {
        return etudiantService.modifier(id, etudiant);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        etudiantService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
