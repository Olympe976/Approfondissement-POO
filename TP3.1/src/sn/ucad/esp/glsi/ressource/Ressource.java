package sn.ucad.esp.glsi.ressource;

public class Ressource implements AutoCloseable {
    private final String nom;

    public Ressource(String nom) {
        this.nom = nom;
        System.out.println("ouverture " + nom);
    }

    public void utiliser() {
        System.out.println("utilisation " + nom);
    }

    @Override
    public void close() {
        System.out.println("fermeture " + nom);
    }
}