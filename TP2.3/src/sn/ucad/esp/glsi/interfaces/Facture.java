package sn.ucad.esp.glsi.interfaces;

public class Facture implements Payable {
    private final double montant;

    public Facture(double montant) {
        this.montant = montant;
    }

    @Override
    public double montantHT() {
        return montant;
    }
}