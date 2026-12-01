package sn.ucad.esp.glsi.enseignement;

import java.util.*;

public class Promotion {
    private final String nom;
    private final List<Etudiant> etudiants = new ArrayList<>();

    public Promotion(String nom) {
        this.nom = nom;
    }

    public void inscrire(Etudiant e) {
        if (!etudiants.contains(e))
            etudiants.add(e);
    }

    public List<Etudiant> getEtudiants() {
        return Collections.unmodifiableList(etudiants);
    }

    public String getNom() {
        return nom;
    }
}