package sn.ucad.esp.glsi.facturation;

import java.util.*;

public class Facture {
    private final String numero;
    private final List<LigneFacture> lignes = new ArrayList<>();

    public Facture(String numero) {
        this.numero = numero;
    }

    public void ajouterLigne(String designation, int quantite, double prixUnitaire) {
        lignes.add(new LigneFacture(designation, quantite, prixUnitaire));
    }

    public double total() {
        double t = 0;
        for (LigneFacture l : lignes)
            t += l.montant();
        return t;
    }

    public String getNumero() {
        return numero;
    }

    public List<String> descriptions() {
        List<String> r = new ArrayList<>();
        for (LigneFacture l : lignes)
            r.add(l.designation() + " x" + l.quantite());
        return r;
    }

    private static class LigneFacture {
        private final String designation;
        private final int quantite;
        private final double prixUnitaire;

        LigneFacture(String d, int q, double p) {
            designation = d;
            quantite = q;
            prixUnitaire = p;
        }

        String designation() {
            return designation;
        }

        int quantite() {
            return quantite;
        }

        double montant() {
            return quantite * prixUnitaire;
        }
    }
}