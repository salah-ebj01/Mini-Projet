package com.example.sge.service;

import com.example.sge.model.Filiere;
import com.example.sge.model.Module;
import com.example.sge.repository.ModuleRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ModuleService {

    private final ModuleRepository moduleRepository;
    private final FiliereService filiereService;

    public ModuleService(ModuleRepository moduleRepository, FiliereService filiereService) {
        this.moduleRepository = moduleRepository;
        this.filiereService = filiereService;
    }

    public List<Module> lister() {
        return moduleRepository.findAll();
    }

    public Module chercher(Long id) {
        return moduleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Module introuvable: " + id));
    }

    public List<Module> listerParFiliere(Long filiereId) {
        return moduleRepository.findByFiliereId(filiereId);
    }

    public Module ajouter(Module module) {
        rattacherFiliere(module);
        return moduleRepository.save(module);
    }

    public Module modifier(Long id, Module module) {
        Module existant = chercher(id);
        existant.setNom(module.getNom());
        existant.setCode(module.getCode());
        existant.setCoefficient(module.getCoefficient());
        existant.setFiliere(module.getFiliere());
        rattacherFiliere(existant);
        return moduleRepository.save(existant);
    }

    public void supprimer(Long id) {
        moduleRepository.delete(chercher(id));
    }

    private void rattacherFiliere(Module module) {
        if (module.getFiliere() != null && module.getFiliere().getId() != null) {
            Filiere filiere = filiereService.chercher(module.getFiliere().getId());
            module.setFiliere(filiere);
        }
    }
}
