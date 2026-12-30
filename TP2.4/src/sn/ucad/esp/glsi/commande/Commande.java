package sn.ucad.esp.glsi.commande;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Commande {
    private final String numero;
    private final List<LigneCommande> lignes = new ArrayList<>();

    public Commande(String numero){
        if(numero == null || numero.isBlank())
            throw new IllegalArgumentException("Numéro de commande invalide");

        this.numero = numero;
    }

    public void ajouter(String p, int q, double prix){
        if(q <= 0)
            throw new IllegalArgumentException("Quantité invalide");

        if(prix <= 0)
            throw new IllegalArgumentException("Prix invalide");

        lignes.add(new LigneCommande(p, q, prix));
    }

    public double total(){
        double total = 0;
        for(LigneCommande l : lignes){
            total += l.montant();
        }
        return total;
    }

    public String getNumero(){
        return this.numero;
    }

    public List<LigneCommande> getLignes() {
//        List<String> d = new ArrayList<>();
//        for(LigneCommande l : lignes){
//            d.add(l.getProduit() + " x" + l.getQuantite());
//        }
        return Collections.unmodifiableList(lignes);
        //return Collections.unmodifiableList(d);
    }

    @Override
    public String toString(){
        String chaine = "Commande " + this.getNumero();
        for(LigneCommande l : lignes){
            chaine += "\n\t" + l.toString();
        }
        return chaine;
    }

    public static class LigneCommande{
        private final String produit;
        private final int quantite;
        private final double prix;

        LigneCommande(String produit, int quantite, double prix){
            this.prix = prix;
            this.produit = produit;
            this.quantite = quantite;
        }

        String getProduit(){
            return this.produit;
        }

        int getQuantite(){
            return this.quantite;
        }

        double montant(){
            return this.quantite * this.prix;
        }

        @Override
        public String toString(){
            return "Produit :" + this.produit + "\tQuantite: " + this.quantite + "\tPrix: " + this.prix;
        }
    }
}