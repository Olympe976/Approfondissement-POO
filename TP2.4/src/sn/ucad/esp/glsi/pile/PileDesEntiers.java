package sn.ucad.esp.glsi.pile;

public class PileDesEntiers {
    private Maillon sommet;

    /* Début de la classe interne et récursive pour décrire un maillon de la pile */
    private class Maillon {
        int valeur; // Valeur contenue dans un maillon de la pile
        Maillon suivant; // Adresse du maillon suivant de la pile

        // Constructeur de Maillon
        Maillon(int donnee, Maillon tete) {
            valeur = donnee;
            suivant = tete;
        }
    }
    /* Fin de la classe interne et récursive Maillon */

    // Constructeur de PileDesEntiers
    public PileDesEntiers() {
        sommet=null;
    }

    // Récupérer la valeur au sommet de la pile
    public int sommet() {
        return sommet.valeur;
    }

    // Test si la pile est vide
    public boolean estVide() {
        return sommet==null ? true : false;
    }

    // Ajout d'un maillon au sommet de la pile
    public void empiler(int donne) {
        sommet = new Maillon(donne, sommet);
    }

    // Suppression du maillon qui est au sommet de la pile
    public int depiler() {
        int donnee = this.sommet();
        sommet = sommet.suivant;
        return donnee;
    }

    // Affichage des valeurs de la pile
    public void afficher() {
        Maillon tete = this.sommet;
        if (tete == null) {
            System.out.println("La pile est vide !");
        }
        else {
            while (tete != null) {
                System.out.println(tete.valeur);
                tete = tete.suivant;
            }
        }
    }

    // Affichage des valeurs de la pile
    public void afficherP() {
        PileDesEntiers tete = this;
        if (tete.estVide()) {
            System.out.println("La pile est vide !");
        }
        else {
            while (!tete.estVide()) {
                System.out.println(tete.sommet());
                depiler();
            }
        }
    }

    public static void main(String[] args) {
        PileDesEntiers p = new PileDesEntiers();
        // Empilement des 5 premiers entiers naturels
        for(int i=1;i<=5;i++) {
            p.empiler(i);
        }
        System.out.println("Affichage de la pile");
        p.afficher();
    }
}