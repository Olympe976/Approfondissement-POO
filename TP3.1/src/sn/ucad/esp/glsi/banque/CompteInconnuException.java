package sn.ucad.esp.glsi.banque;

public class CompteInconnuException extends Exception{
    private final String numeroCompte;

    public CompteInconnuException(String numero){
        super("Le compte " + numero + " est inconnu!");
        this.numeroCompte = numero;
    }

    public String getNumeroCompte(){
        return numeroCompte;
    }

}
