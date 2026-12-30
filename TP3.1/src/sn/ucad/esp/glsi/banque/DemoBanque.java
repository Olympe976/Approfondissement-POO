package sn.ucad.esp.glsi.banque;

public class DemoBanque {

    // Convertit un texte en entier, renvoie -1 si le texte est invalide
    static int convertir(String texte) {
        try {
            return Integer.parseInt(texte.trim());
        } catch (NumberFormatException e) {
            System.out.println("Entier invalide : " + texte);
            return -1;
        } finally {
            System.out.println("conversion terminee"); // toujours exécuté, même après return
        }
    }

    // Tente un virement et affiche les soldes avant et après
    static void testerVirement(Compte source, Compte destination, double montant) {
        System.out.println("\nVirement de " + montant);
        System.out.println("Avant : source = " + source.getSolde() + ", destination = " + destination.getSolde());
        try {
            source.virer(destination, montant);
            System.out.println("Virement effectué");
        } catch (SoldeInsuffisantException e) {
            System.out.println("Erreur : " + e.getMessage() + ", il manque " + e.getManque());
        }
        System.out.println("Après : source = " + source.getSolde() + ", destination = " + destination.getSolde());
    }

    public static void main(String[] args) {
        System.out.println(convertir(" 42 "));
        System.out.println(convertir("abc"));

        Compte c = new Compte("C001",5000);
        try {
            c.retirer(8000);
        } catch (SoldeInsuffisantException e) {
            System.out.println(e.getMessage() + ", il manque " + e.getManque());
        }


        // Test de la fonction deposer
        System.out.println("\nSolde avant ajout: " + c.getSolde());

        c.deposer(2000);
        System.out.println("Solde apres ajout: " + c.getSolde());

        try {
            c.deposer(-5678);
        }catch(IllegalArgumentException e){
            System.out.println("Erreur: " + e.getMessage());
        }


        // Test de la méthode virer
        Compte a = new Compte("C002",5000);
        Compte b = new Compte("COO3",1000);

        testerVirement(a, b, 2000);
        testerVirement(a, b, 10000);
    }
}