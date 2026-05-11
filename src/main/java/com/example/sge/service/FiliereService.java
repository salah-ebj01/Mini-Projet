package com.example.sge.service;

import com.example.sge.model.Filiere;
import com.example.sge.repository.FiliereRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FiliereService {

    private final FiliereRepository filiereRepository;

    public FiliereService(FiliereRepository filiereRepository) {
        this.filiereRepository = filiereRepository;
    }

    public List<Filiere> lister() {
        return filiereRepository.findAll();
    }

    public Filiere chercher(Long id) {
        return filiereRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Filiere introuvable: " + id));
    }

    public Filiere ajouter(Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    public Filiere modifier(Long id, Filiere filiere) {
        Filiere existante = chercher(id);
        existante.setNom(filiere.getNom());
        existante.setNiveau(filiere.getNiveau());
        existante.setCapacite(filiere.getCapacite());
        return filiereRepository.save(existante);
    }

    public void supprimer(Long id) {
        filiereRepository.delete(chercher(id));
    }
}
