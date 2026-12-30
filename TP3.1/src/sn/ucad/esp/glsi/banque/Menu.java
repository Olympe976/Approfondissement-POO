package sn.ucad.esp.glsi.banque;

import java.util.Scanner;

public class Menu {
    private final Scanner sc;

    public Menu(Scanner sc) {
        this.sc = sc;
    }

    private void afficher() {
        System.out.println("\nMENU");
        System.out.println("1- Ajouter compte");
        System.out.println("2- Créditer un compte");
        System.out.println("3- Retirer de l'argent d'un compte");
        System.out.println("4- Virer d'un compte à un autre");
        System.out.println("0- Quitter");
    }

    // Affiche le menu et redemande le choix jusqu'à ce qu'il soit correct
    public int lireChoix() {
        afficher();
        while (true) {
            System.out.print("Faites votre choix : ");
            try {
                int choix = Integer.parseInt(sc.nextLine().trim());
                if (choix >= 0 && choix <= 4)
                    return choix;
                System.out.println("Le choix doit être compris entre 0 et 4.");
            } catch (NumberFormatException e) {
                System.out.println("Entrez un nombre entier !");
            }
        }
    }
}