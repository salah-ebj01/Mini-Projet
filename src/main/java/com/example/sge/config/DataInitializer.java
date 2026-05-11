package com.example.sge.config;

import com.example.sge.model.Etudiant;
import com.example.sge.model.Filiere;
import com.example.sge.model.Module;
import com.example.sge.model.Note;
import com.example.sge.model.Role;
import com.example.sge.model.Utilisateur;
import com.example.sge.repository.EtudiantRepository;
import com.example.sge.repository.FiliereRepository;
import com.example.sge.repository.ModuleRepository;
import com.example.sge.repository.UtilisateurRepository;
import com.example.sge.service.NoteService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(
            UtilisateurRepository utilisateurRepository,
            FiliereRepository filiereRepository,
            EtudiantRepository etudiantRepository,
            ModuleRepository moduleRepository,
            NoteService noteService,
            PasswordEncoder passwordEncoder) {
        return args -> {
            creerUtilisateurSiAbsent(utilisateurRepository, passwordEncoder, "admin", "admin123", Role.ADMIN);
            creerUtilisateurSiAbsent(utilisateurRepository, passwordEncoder, "user", "user123", Role.USER);

            if (filiereRepository.count() == 0) {
                Filiere filiere = new Filiere();
                filiere.setNom("DSI - Licence");
                filiere.setNiveau("DSI2");
                filiere.setCapacite(30);
                filiere = filiereRepository.save(filiere);

                Etudiant etudiant = new Etudiant();
                etudiant.setNom("BEN MOHAMED");
                etudiant.setPrenom("Aymen");
                etudiant.setEmail("aymen.benmohamed@example.com");
                etudiant.setGroupe("DSI2");
                etudiant.setFiliere(filiere);
                etudiant = etudiantRepository.save(etudiant);

                Module algorithmique = creerModule(moduleRepository, filiere, "Algorithmique", "ALG", 3);
                Module baseDonnees = creerModule(moduleRepository, filiere, "Base de donnees", "BD", 2);
                Module java = creerModule(moduleRepository, filiere, "POO Java", "JAVA", 3);
                Module reseaux = creerModule(moduleRepository, filiere, "Reseaux informatiques", "RES", 2);
                Module maths = creerModule(moduleRepository, filiere, "Mathematiques discretes", "MATH", 2);

                creerNote(noteService, etudiant, algorithmique, 15.5);
                creerNote(noteService, etudiant, baseDonnees, 13);
                creerNote(noteService, etudiant, java, 17);
                creerNote(noteService, etudiant, reseaux, 11.5);
                creerNote(noteService, etudiant, maths, 14);
            }
        };
    }

    private void creerUtilisateurSiAbsent(
            UtilisateurRepository repository,
            PasswordEncoder passwordEncoder,
            String username,
            String password,
            Role role) {
        if (repository.existsByUsername(username)) {
            return;
        }
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setUsername(username);
        utilisateur.setPassword(passwordEncoder.encode(password));
        utilisateur.setRole(role);
        repository.save(utilisateur);
    }

    private Module creerModule(ModuleRepository repository, Filiere filiere, String nom, String code, double coefficient) {
        Module module = new Module();
        module.setNom(nom);
        module.setCode(code);
        module.setCoefficient(coefficient);
        module.setFiliere(filiere);
        return repository.save(module);
    }

    private void creerNote(NoteService noteService, Etudiant etudiant, Module module, double valeur) {
        Note note = new Note();
        note.setEtudiant(etudiant);
        note.setModule(module);
        note.setValeur(valeur);
        noteService.ajouterNote(note);
    }
}
