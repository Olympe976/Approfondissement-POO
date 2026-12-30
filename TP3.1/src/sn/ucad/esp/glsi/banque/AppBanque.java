package sn.ucad.esp.glsi.banque;

import java.util.Scanner;

public class AppBanque {

    public static void main(String[] args) {
        // Un seul Scanner, partagé par la banque, le menu et cette classe
        Scanner sc = new Scanner(System.in);
        Banque banque = new Banque(sc);
        Menu menu = new Menu(sc);

        int choix = -1; // valeur différente de 0 pour entrer dans la boucle
        while (choix != 0) {
            choix = menu.lireChoix();
            System.out.println(); // sépare le menu de l'opération

            // Le try est dans la boucle : après une erreur, on revient au menu
            try {
                switch (choix) {
                    case 1:
                        banque.ajouter();
                        break;
                    case 2:
                        crediter(banque, sc);
                        break;
                    case 3:
                        retirer(banque, sc);
                        break;
                    case 4:
                        virer(banque, sc);
                        break;
                    case 0:
                        System.out.println("Au revoir !");
                        break;
                }
            } catch (CompteInconnuException e) {
                // Levée par banque.trouver()
                System.out.println("\nErreur : " + e.getMessage());
            } catch (SoldeInsuffisantException e) {
                // Levée par compte.retirer(), directement ou via virer()
                System.out.println("\nErreur : " + e.getMessage() + ", il manque " + e.getManque());
            } catch (NumberFormatException e) {
                // Levée par Double.parseDouble() si le montant n'est pas un nombre
                System.out.println("\nErreur : entrez un nombre valide !");
            } catch (IllegalArgumentException e) {
                // Montant négatif ou nul. Placée après NumberFormatException, sa classe fille
                System.out.println("\nErreur : " + e.getMessage());
            }
        }
    }

    // Choix 2 : dépose un montant sur un compte
    private static void crediter(Banque banque, Scanner sc) throws CompteInconnuException {
        Compte compte = banque.trouver(lireTexte(sc, "Numéro du compte à créditer : "));
        System.out.println("Solde actuel : " + compte.getSolde());

        compte.deposer(lireMontant(sc));
        System.out.println("\nDépôt effectué. Nouveau solde : " + compte.getSolde());
    }

    // Choix 3 : retire un montant d'un compte
    private static void retirer(Banque banque, Scanner sc) throws CompteInconnuException, SoldeInsuffisantException {
        Compte compte = banque.trouver(lireTexte(sc, "Numéro du compte à débiter : "));
        System.out.println("Solde actuel : " + compte.getSolde());

        compte.retirer(lireMontant(sc));
        System.out.println("\nRetrait effectué. Nouveau solde : " + compte.getSolde());
    }

    // Choix 4 : vire un montant d'un compte à un autre
    private static void virer(Banque banque, Scanner sc) throws CompteInconnuException, SoldeInsuffisantException {
        // On vérifie que les deux comptes existent avant de demander le montant
        Compte source = banque.trouver(lireTexte(sc, "Numéro du compte source : "));
        Compte destination = banque.trouver(lireTexte(sc, "Numéro du compte de destination : "));

        System.out.println("\nSoldes avant : " + source.getNumero() + " = " + source.getSolde()
                + " | " + destination.getNumero() + " = " + destination.getSolde());

        source.virer(destination, lireMontant(sc));

        System.out.println("\nVirement effectué.");
        System.out.println("Soldes après : " + source.getNumero() + " = " + source.getSolde()
                + " | " + destination.getNumero() + " = " + destination.getSolde());
    }


    // Affiche un message et renvoie le texte saisi, sans espaces autour
    private static String lireTexte(Scanner sc, String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    // Lit un montant (NumberFormatException si ce n'est pas un nombre)
    private static double lireMontant(Scanner sc) {
        return Double.parseDouble(lireTexte(sc, "Montant : "));
    }
}