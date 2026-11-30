package sn.ucad.esp.glsi.interfaces;

public class Loyer implements Payable, Comparable<Loyer> {
    private final double mensuel;

    public Loyer(double mensuel) {
        this.mensuel = mensuel;
    }

    @Override
    public double montantHT() {
        return mensuel;
    }

    @Override
    public double montantTTC() {
        return mensuel;
    }

    @Override
    public int compareTo(Loyer autre) {
        return Double.compare(mensuel, autre.mensuel);
    }
}