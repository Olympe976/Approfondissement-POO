package sn.ucad.esp.glsi.conflit;

public interface Payable {
    default double montant() {
        return 10000;
    }
}
