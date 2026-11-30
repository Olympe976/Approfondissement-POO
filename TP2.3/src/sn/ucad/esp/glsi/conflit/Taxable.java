package sn.ucad.esp.glsi.conflit;

public interface Taxable {
    default double montant() {
        return 1800;
    }
}
