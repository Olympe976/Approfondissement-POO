package sn.ucad.esp.glsi.abstraite;

public abstract class Forme implements Comparable<Forme> {
    private final String nom;

    protected Forme(String nom) {
        this.nom = nom;
    }

    public abstract double aire();
    public abstract double perimetre();

    public String description() {
        return String.format("%s : aire = %.2f, perimetre = %.2f", nom, aire(), perimetre());
    }

    @Override
    public int compareTo(Forme f){
        return Double.compare(this.aire(), f.aire());
    }
}