package sn.ucad.esp.glsi.banque;

public class SoldeInsuffisantException extends Exception {
    private final double manque; // information utile pour l'appelant

    public SoldeInsuffisantException(String message, double manque) {
        super(message);
        this.manque = manque;
    }

    public double getManque() {
        return manque;
    }
}