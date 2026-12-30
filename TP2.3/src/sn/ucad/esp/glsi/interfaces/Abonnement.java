package sn.ucad.esp.glsi.interfaces;

public class Abonnement implements Payable{
    private final static double PRIX_MENSUEL = 5000;
    private final int nombreMois;

    public Abonnement(int nombreMois){
        if(nombreMois <= 0 )
            throw new IllegalArgumentException("Nombre de mois invalide! Le nombre de mois doit être strictement supérieur à 0");

        this.nombreMois = nombreMois;
    }

    @Override
    public double montantHT(){
        return this.nombreMois * PRIX_MENSUEL;
    }
}
