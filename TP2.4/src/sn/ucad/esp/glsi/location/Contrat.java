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
        if(dateDebut == null)
            throw new IllegalArgumentException("Date invalide");
        if(b == null)
            throw new IllegalArgumentException("Bien invalide");
        if(l == null)
            throw new IllegalArgumentException("Locataire invalide");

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
        if(date == null)
            throw new IllegalArgumentException("Date invalide");
        if(montant <= 0)
            throw new IllegalArgumentException("Montant invalide");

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
    }
}
