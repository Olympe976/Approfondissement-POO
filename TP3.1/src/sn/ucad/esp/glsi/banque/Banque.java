package sn.ucad.esp.glsi.banque;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Banque {
    private final List<Compte> comptes = new ArrayList<>();
    private final Scanner sc;

    public Banque(Scanner sc) {
        this.sc = sc;
    }

    // Vérifie si un numéro est déjà utilisé
    private boolean existe(String numero) {
        for (Compte c : comptes) {
            if (c.getNumero().equals(numero))
                return true;
        }
        return false;
    }

    // Redemande le numéro tant qu'il est vide ou déjà utilisé
    private String lireNumero() {
        while (true) {
            System.out.print("Numéro du compte : ");
            String numero = sc.nextLine().trim();
            if (numero.isEmpty())
                System.out.println("Le numéro est obligatoire.");
            else if (existe(numero))
                System.out.println("Le compte " + numero + " existe déjà.");
            else
                return numero;
        }
    }

    // Lit les informations d'un compte, le crée et l'ajoute à la banque
    public void ajouter() {
        String numero = lireNumero();
        while (true) {
            System.out.print("Solde initial : ");
            try {
                double solde = Double.parseDouble(sc.nextLine());
                comptes.add(new Compte(numero, solde));
                System.out.println("\nCompte " + numero + " ajouté.");
                return;
            } catch (NumberFormatException e) {
                System.out.println("Entrez un nombre valide !");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    //Chercher un compte et le retourne, sinon lever une exception
    public Compte trouver(String numero) throws CompteInconnuException{
        for(Compte c: comptes){
            if(c.getNumero().equals(numero))
                return c;
        }
        throw new CompteInconnuException(numero);
    }
}