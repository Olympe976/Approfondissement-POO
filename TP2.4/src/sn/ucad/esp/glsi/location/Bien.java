package sn.ucad.esp.glsi.location;

public class Bien {
    private String code;
    private String adresse;
    private double loyer;

    public Bien(String code, String adresse, double loyer){
        if(code == null || code.isBlank())
            throw new IllegalArgumentException("Code invalide");
        if(adresse == null || adresse.isBlank())
            throw new IllegalArgumentException("Adresse invalide");
        if(loyer <= 0)
            throw new IllegalArgumentException("Loyer invalide. Le loyer doit etre supérieur à 0");

        this.adresse = adresse;
        this.code = code;
        this.loyer = loyer;
    }

    public double getLoyer() {
        return loyer;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return code + " : " + adresse + " (" + loyer + " FCFA/mois)";
    }
}
