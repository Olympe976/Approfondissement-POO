package sn.ucad.esp.glsi.abstraite;

public class Cercle extends Forme {
    private final double rayon;

    public Cercle(double rayon) {
        super("Cercle");
        this.rayon = rayon;
    }

    @Override
    public double aire() {
        return Math.PI * rayon * rayon;
    }

    @Override
    public double perimetre() {
        return 2 * Math.PI * rayon;
    }
}