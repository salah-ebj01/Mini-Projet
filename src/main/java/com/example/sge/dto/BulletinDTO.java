package com.example.sge.dto;

import com.example.sge.model.Etudiant;
import com.example.sge.model.Note;
import java.util.ArrayList;
import java.util.List;

public class BulletinDTO {

    private Etudiant etudiant;
    private List<Note> notes = new ArrayList<>();
    private double moyenneGenerale;
    private String mention;
    private boolean admis;
    private double totalCoefficients;
    private double totalPondere;

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public List<Note> getNotes() {
        return notes;
    }

    public void setNotes(List<Note> notes) {
        this.notes = notes;
    }

    public double getMoyenneGenerale() {
        return moyenneGenerale;
    }

    public void setMoyenneGenerale(double moyenneGenerale) {
        this.moyenneGenerale = moyenneGenerale;
    }

    public String getMention() {
        return mention;
    }

    public void setMention(String mention) {
        this.mention = mention;
    }

    public boolean isAdmis() {
        return admis;
    }

    public void setAdmis(boolean admis) {
        this.admis = admis;
    }

    public double getTotalCoefficients() {
        return totalCoefficients;
    }

    public void setTotalCoefficients(double totalCoefficients) {
        this.totalCoefficients = totalCoefficients;
    }

    public double getTotalPondere() {
        return totalPondere;
    }

    public void setTotalPondere(double totalPondere) {
        this.totalPondere = totalPondere;
    }
}
