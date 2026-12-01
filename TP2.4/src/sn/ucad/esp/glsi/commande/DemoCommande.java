package sn.ucad.esp.glsi.commande;

public class DemoCommande {
    public static void main(String[] args){
        Commande c = new Commande("2026-12-1-0001");
        c.ajouter("Chargeur", 2, 250000);
        c.ajouter("Stylo", 5, 500);

        // Affichage de la commande
        System.out.println("Commande " + c.getNumero());
        for(String l : c.getLignes())
            System.out.println(" " + l);
        System.out.println(" Total : " + c.total());

        // Test d'une ligne avec quantite <= 0
        try{
            c.ajouter("Cahier", 0, 1000);
        }
        catch (IllegalArgumentException e){
            System.out.println("Ajout d'une ligne avec quantite <= 0 refusé : " + e.getMessage());
        }

        // Test de modification de la liste des lignes depuis l'extérieur
        try {
            c.getLignes().clear();
        }
        catch (UnsupportedOperationException e){
            System.out.println("getLignes().clear() refusé : liste non modifiable depuis l'extérieur");
        }
    }
}