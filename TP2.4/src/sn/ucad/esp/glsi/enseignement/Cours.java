package sn.ucad.esp.glsi.enseignement;

public class Cours {
    private final String intitule;
    private Enseignant enseignant;

    public Cours(String intitule) {
        this.intitule = intitule;
    }

    void setEnseignant(Enseignant e) {
        this.enseignant = e;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public String getIntitule() {
        return intitule;
    }
}