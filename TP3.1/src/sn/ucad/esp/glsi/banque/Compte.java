package sn.ucad.esp.glsi.banque;

public class Compte {
    private double solde;
    private final String numero;

    public Compte(String numero, double solde) {
        if (solde < 0)
            throw new IllegalArgumentException("Le solde initial ne peut pas être négatif : " + solde);
        this.numero = numero;
        this.solde = solde;
    }

    public void retirer(double montant) throws SoldeInsuffisantException {
        if (montant <= 0)
            throw new IllegalArgumentException("Montant invalide : " + montant);
        if (montant > solde)
            throw new SoldeInsuffisantException("Solde insuffisant", montant - solde);
        solde -= montant;
    }

    public void deposer(double montant){
        if(montant <= 0.0)
            throw new IllegalArgumentException("Le montant doit être supérieur à 0!");

        solde += montant;
    }

    public void virer(Compte destination, double montant) throws SoldeInsuffisantException{
        if(destination == null)
            throw new IllegalArgumentException("Compte de destination invalide");

        this.retirer(montant);
        destination.deposer(montant);

    }

    public double getSolde() {
        return solde;
    }

    public String getNumero(){
        return numero;
    }
}