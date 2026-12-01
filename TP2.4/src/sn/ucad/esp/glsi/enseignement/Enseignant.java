package sn.ucad.esp.glsi.enseignement;

import java.util.*;

public class Enseignant {
    private final String nom;
    private final List<Cours> cours = new ArrayList<>();

    public Enseignant(String nom) {
        this.nom = nom;
    }

    public void affecter(Cours c) {
        if (!cours.contains(c)) {
            cours.add(c);
            c.setEnseignant(this);
        }
    }

    public List<Cours> getCours() {
        return Collections.unmodifiableList(cours);
    }

    public String getNom() {
        return nom;
    }
}