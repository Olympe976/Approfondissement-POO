package sn.ucad.esp.glsi.abstraite;

public class Rectangle extends Forme {
    private final double largeur, hauteur;

    public Rectangle(double largeur, double hauteur) {
        super("Rectangle");
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    @Override
    public double aire() {
        return largeur * hauteur;
    }

    @Override
    public double perimetre() {
        return 2 * (largeur + hauteur);
    }
}