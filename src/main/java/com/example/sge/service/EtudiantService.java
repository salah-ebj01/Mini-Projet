package com.example.sge.service;

import com.example.sge.model.Etudiant;
import com.example.sge.model.Filiere;
import com.example.sge.repository.EtudiantRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final FiliereService filiereService;

    public EtudiantService(EtudiantRepository etudiantRepository, FiliereService filiereService) {
        this.etudiantRepository = etudiantRepository;
        this.filiereService = filiereService;
    }

    public List<Etudiant> lister() {
        return etudiantRepository.findAll();
    }

    public Etudiant chercher(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant introuvable: " + id));
    }

    public List<Etudiant> listerParFiliere(Long filiereId) {
        return etudiantRepository.findByFiliereId(filiereId);
    }

    public Etudiant ajouter(Etudiant etudiant) {
        rattacherFiliere(etudiant);
        return etudiantRepository.save(etudiant);
    }

    public Etudiant modifier(Long id, Etudiant etudiant) {
        Etudiant existant = chercher(id);
        existant.setNom(etudiant.getNom());
        existant.setPrenom(etudiant.getPrenom());
        existant.setEmail(etudiant.getEmail());
        existant.setGroupe(etudiant.getGroupe());
        existant.setFiliere(etudiant.getFiliere());
        rattacherFiliere(existant);
        return etudiantRepository.save(existant);
    }

    public Etudiant sauvegarder(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    public void supprimer(Long id) {
        etudiantRepository.delete(chercher(id));
    }

    private void rattacherFiliere(Etudiant etudiant) {
        if (etudiant.getFiliere() != null && etudiant.getFiliere().getId() != null) {
            Filiere filiere = filiereService.chercher(etudiant.getFiliere().getId());
            etudiant.setFiliere(filiere);
        }
    }
}
