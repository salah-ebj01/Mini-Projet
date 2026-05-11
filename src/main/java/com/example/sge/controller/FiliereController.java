package com.example.sge.controller;

import com.example.sge.model.Filiere;
import com.example.sge.service.FiliereService;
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
@RequestMapping("/filieres")
public class FiliereController {

    private final FiliereService filiereService;

    public FiliereController(FiliereService filiereService) {
        this.filiereService = filiereService;
    }

    @GetMapping
    public List<Filiere> lister() {
        return filiereService.lister();
    }

    @GetMapping("/{id}")
    public Filiere chercher(@PathVariable Long id) {
        return filiereService.chercher(id);
    }

    @PostMapping
    public ResponseEntity<Filiere> ajouter(@Valid @RequestBody Filiere filiere) {
        return ResponseEntity.status(HttpStatus.CREATED).body(filiereService.ajouter(filiere));
    }

    @PutMapping("/{id}")
    public Filiere modifier(@PathVariable Long id, @Valid @RequestBody Filiere filiere) {
        return filiereService.modifier(id, filiere);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        filiereService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
