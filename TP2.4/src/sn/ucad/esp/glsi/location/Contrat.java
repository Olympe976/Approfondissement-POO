package sn.ucad.esp.glsi.location;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Contrat {
    private final LocalDate dateDebut;
    private final Bien bien;
    private final Locataire locataire;
    private final List<Paiement> paiements = new ArrayList<>();

    public Contrat(LocalDate dateDebut, Bien b, Locataire l){
        if(dateDebut == null || dateDebut.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Date invalide: la date ne doit pas être nulle ou postérieure à la date d'aujourd'hui");
        if(b == null)
            throw new IllegalArgumentException("Bien invalide: le bien ne doit pas être nul");
        if(l == null)
            throw new IllegalArgumentException("Locataire invalide: le locataire ne doit pas être nul");

        this.dateDebut = dateDebut;
        this.bien = b;
        this.locataire = l;
    }

    public Bien getBien() {
        return bien;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public Locataire getLocataire() {
        return locataire;
    }

    public void enregistrerPaiement(LocalDate date, double montant){
        if(date == null || date.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Date invalide: la date ne doit pas être nulle ou postérieure à la date d'aujourd'hui");
        if(montant <= 0)
            throw new IllegalArgumentException("Montant invalide: le montant doit être strictement supérieur à 0");

        this.paiements.add(new Paiement(date,montant));
    }

    public List<Paiement> getPaiements() {
        return Collections.unmodifiableList(paiements);
    }

    public double totalPaye(){
        double t = 0;
        for(Paiement p : paiements){
            t += p.getMontant();
        }
        return t;
    }

    @Override
    public String toString() {
        String chaine = "Contrat: \n\tdateDebut = " + this.dateDebut
                + "\n\tbien = " + this.bien
                + "\n\tlocataire = " + this.locataire
                + "\n\ttotalPaye = " + this.totalPaye();
        for (Paiement p : paiements) {
            chaine += "\n\t" + p.toString();
        }
        return chaine;
    }

    public static class Paiement{
        private final LocalDate date;
        private final double montant;

        private Paiement(LocalDate date, double montant){
            this.date = date;
            this.montant = montant;
        }

        public double getMontant() {
            return montant;
        }

        public LocalDate getDate() {
            return date;
        }

        @Override
        public String toString() {
            return "Paiement: " + "date : " + date + ", montant = " + montant;

        }
    }
}
