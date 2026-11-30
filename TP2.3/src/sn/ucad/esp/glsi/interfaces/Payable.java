package sn.ucad.esp.glsi.interfaces;

public interface Payable {
    double TAUX_TVA = 0.18;

    double montantHT();

    default double montantTTC() {
        return montantHT() * (1 + TAUX_TVA);
    }

    static String formater(double montant) {
        return String.format("%,.0f FCFA", montant);
    }
}