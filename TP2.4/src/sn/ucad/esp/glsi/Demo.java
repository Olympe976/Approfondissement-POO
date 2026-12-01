package sn.ucad.esp.glsi;

import sn.ucad.esp.glsi.facturation.*;
import sn.ucad.esp.glsi.enseignement.*;
import sn.ucad.esp.glsi.impression.*;

// Demo.java
public class Demo {
    public static void main(String[] args) {
        // Mise en oeuvre de l'agrégation
        Etudiant awa = new Etudiant("E001", "Awa Diop");
        Etudiant moussa = new Etudiant("E002", "Moussa Fall");
        Promotion l3 = new Promotion("L3 Informatique");
        l3.inscrire(awa);
        l3.inscrire(moussa);
        l3.inscrire(awa); // doublon ignoré
        Promotion l3b = new Promotion("L3 Groupe B");
        l3b.inscrire(awa); // le même étudiant dans deux promotions
        System.out.println("Nombre d'étudiants par promotion : " + l3.getEtudiants().size() + " et " + l3b.getEtudiants().size());
        l3 = null; // la promotion disparaît, l'étudiant existe encore
        System.out.println("Nom de l'étudiant : " + awa.nom());
        try {
            l3b.getEtudiants().add(moussa);
        }
        catch (UnsupportedOperationException e) {
            System.out.println("liste protégée");
        }
        // Mise en oeuvre de l'association
        Enseignant ens = new Enseignant("Dr Ba");
        Cours poo = new Cours("POO avancée");
        Cours bd = new Cours("Bases de données");
        ens.affecter(poo);
        ens.affecter(bd);
        System.out.println(ens.getCours().size() + " cours " + " pour l'enseignant " + poo.getEnseignant().getNom());
        // Mise en oeuvre de la composition et dépendance
        Facture f = new Facture("F-2026-001");
        f.ajouterLigne("Cahier", 10, 500);
        f.ajouterLigne("Stylo", 20, 150);
        new Imprimeur().imprimer(f);
    }
}