package com.example.sge.service;

import com.example.sge.dto.BulletinDTO;
import com.example.sge.model.Etudiant;
import com.example.sge.model.Note;
import com.example.sge.repository.NoteRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final EtudiantService etudiantService;
    private final ModuleService moduleService;

    public NoteService(NoteRepository noteRepository, EtudiantService etudiantService, ModuleService moduleService) {
        this.noteRepository = noteRepository;
        this.etudiantService = etudiantService;
        this.moduleService = moduleService;
    }

    @Transactional
    public Note ajouterNote(Note note) {
        validerNote(note);
        rattacherRelations(note);
        Note saved = noteRepository.save(note);
        mettreAJourMoyenne(saved.getEtudiant().getId());
        return saved;
    }

    public List<Note> listerParEtudiant(Long etudiantId) {
        return noteRepository.findByEtudiantId(etudiantId);
    }

    public List<Note> listerParModule(Long moduleId) {
        return noteRepository.findByModuleId(moduleId);
    }

    public Double calculerMoyenne(Long etudiantId) {
        Double moyenne = noteRepository.calculerMoyenne(etudiantId);
        return moyenne == null ? 0.0 : moyenne;
    }

    @Transactional
    public void mettreAJourMoyenne(Long etudiantId) {
        Etudiant etudiant = etudiantService.chercher(etudiantId);
        etudiant.setMoyenne(calculerMoyennePonderee(etudiantId));
        etudiantService.sauvegarder(etudiant);
    }

    @Transactional
    public Note modifier(Long id, Note note) {
        Note existante = chercher(id);
        existante.setValeur(note.getValeur());
        validerNote(existante);
        Note saved = noteRepository.save(existante);
        mettreAJourMoyenne(saved.getEtudiant().getId());
        return saved;
    }

    @Transactional
    public void supprimer(Long id) {
        Note note = chercher(id);
        Long etudiantId = note.getEtudiant().getId();
        noteRepository.delete(note);
        noteRepository.flush();
        mettreAJourMoyenne(etudiantId);
    }

    public Note chercher(Long id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Note introuvable: " + id));
    }

    public BulletinDTO construireBulletin(Etudiant etudiant) {
        List<Note> notes = listerParEtudiant(etudiant.getId());
        BulletinDTO bulletin = new BulletinDTO();
        double totalCoefficients = notes.stream()
                .filter(note -> note.getModule() != null)
                .mapToDouble(note -> note.getModule().getCoefficient())
                .sum();
        double totalPondere = notes.stream()
                .filter(note -> note.getModule() != null)
                .mapToDouble(note -> note.getValeur() * note.getModule().getCoefficient())
                .sum();
        double moyenne = totalCoefficients == 0 ? 0 : totalPondere / totalCoefficients;

        bulletin.setEtudiant(etudiant);
        bulletin.setNotes(notes);
        bulletin.setTotalCoefficients(totalCoefficients);
        bulletin.setTotalPondere(totalPondere);
        bulletin.setMoyenneGenerale(moyenne);
        bulletin.setMention(calculerMention(moyenne));
        bulletin.setAdmis(moyenne >= 10);
        return bulletin;
    }

    public String calculerMention(double moyenne) {
        if (moyenne >= 16) {
            return "Excellent";
        }
        if (moyenne >= 14) {
            return "Tres bien";
        }
        if (moyenne >= 12) {
            return "Bien";
        }
        if (moyenne >= 10) {
            return "Passable";
        }
        return "Ajourne";
    }

    private double calculerMoyennePonderee(Long etudiantId) {
        List<Note> notes = listerParEtudiant(etudiantId);
        double totalCoefficients = notes.stream()
                .filter(note -> note.getModule() != null)
                .mapToDouble(note -> note.getModule().getCoefficient())
                .sum();
        double totalPondere = notes.stream()
                .filter(note -> note.getModule() != null)
                .mapToDouble(note -> note.getValeur() * note.getModule().getCoefficient())
                .sum();
        return totalCoefficients == 0 ? calculerMoyenne(etudiantId) : totalPondere / totalCoefficients;
    }

    private void validerNote(Note note) {
        if (note.getValeur() < 0 || note.getValeur() > 20) {
            throw new IllegalArgumentException("La note doit etre entre 0 et 20");
        }
    }

    private void rattacherRelations(Note note) {
        if (note.getEtudiant() == null || note.getEtudiant().getId() == null) {
            throw new IllegalArgumentException("L'etudiant est obligatoire");
        }
        if (note.getModule() == null || note.getModule().getId() == null) {
            throw new IllegalArgumentException("Le module est obligatoire");
        }
        note.setEtudiant(etudiantService.chercher(note.getEtudiant().getId()));
        note.setModule(moduleService.chercher(note.getModule().getId()));
    }
}
