package sn.ucad.esp.glsi.location;

public class Locataire {
    private final String nom;

    public Locataire(String nom){
        if(nom == null || nom.isBlank())
            throw new IllegalArgumentException("Nom invalide");

        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    @Override
    public String toString() {
        return nom;
    }
}
