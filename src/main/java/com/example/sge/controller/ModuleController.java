package com.example.sge.controller;

import com.example.sge.model.Module;
import com.example.sge.service.ModuleService;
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
@RequestMapping("/modules")
public class ModuleController {

    private final ModuleService moduleService;

    public ModuleController(ModuleService moduleService) {
        this.moduleService = moduleService;
    }

    @GetMapping
    public List<Module> lister() {
        return moduleService.lister();
    }

    @GetMapping("/{id}")
    public Module chercher(@PathVariable Long id) {
        return moduleService.chercher(id);
    }

    @GetMapping("/filiere/{filiereId}")
    public List<Module> listerParFiliere(@PathVariable Long filiereId) {
        return moduleService.listerParFiliere(filiereId);
    }

    @PostMapping
    public ResponseEntity<Module> ajouter(@Valid @RequestBody Module module) {
        return ResponseEntity.status(HttpStatus.CREATED).body(moduleService.ajouter(module));
    }

    @PutMapping("/{id}")
    public Module modifier(@PathVariable Long id, @Valid @RequestBody Module module) {
        return moduleService.modifier(id, module);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        moduleService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
