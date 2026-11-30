package sn.ucad.esp.glsi.conflit;

public class Colis implements Payable, Taxable {

    @Override
    public double montant() {
        return Payable.super.montant() + Taxable.super.montant();
    }

    public static void main(String[] args) {
        System.out.println(new Colis().montant());
    }
}