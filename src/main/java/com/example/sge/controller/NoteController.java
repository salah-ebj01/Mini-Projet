package com.example.sge.controller;

import com.example.sge.model.Note;
import com.example.sge.service.NoteService;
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
@RequestMapping("/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping
    public ResponseEntity<Note> ajouter(@Valid @RequestBody Note note) {
        return ResponseEntity.status(HttpStatus.CREATED).body(noteService.ajouterNote(note));
    }

    @GetMapping("/etudiant/{id}")
    public List<Note> listerParEtudiant(@PathVariable Long id) {
        return noteService.listerParEtudiant(id);
    }

    @GetMapping("/module/{id}")
    public List<Note> listerParModule(@PathVariable Long id) {
        return noteService.listerParModule(id);
    }

    @GetMapping("/moyenne/{etudiantId}")
    public Double calculerMoyenne(@PathVariable Long etudiantId) {
        return noteService.calculerMoyenne(etudiantId);
    }

    @PutMapping("/{id}")
    public Note modifier(@PathVariable Long id, @Valid @RequestBody Note note) {
        return noteService.modifier(id, note);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        noteService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
