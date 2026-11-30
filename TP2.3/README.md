# TP 2.3 : Gestion des paiements et des formes

Séquence 2, Objectif 2.3 : Utiliser des classes abstraites et des interfaces (Exercice 36).

## Énoncé

1. Recopier les classes `Forme`, `Cercle`, `Rectangle`, `Payable`, `Facture`, `Loyer`, `Demo` (fusionner en un seul fichier les deux fichiers `Demo.java`).
2. Compiler et comparer la sortie avec celle du cours.
3. Ajouter `Triangle` (trois côtés, formule de Héron) à la hiérarchie `Forme`, et vérifier que `Demo` fonctionne sans modification.
4. Écrire une méthode `formePlusGrande(List<Forme>)` qui renvoie la forme d'aire maximale. En cas d'égalité, renvoyer la première. En cas de liste vide, renvoyer `null`.
5. Ajouter `Abonnement implements Payable` dont le montant HT est de 5 000 FCFA par mois, multiplié par le nombre de mois.
6. Trier une liste de formes par aire croissante (avec l'interface `java.util.Comparator`).
7. Établir le diagramme de classes de l'ensemble.

Le dossier contient aussi deux exercices d'activité de l'Objectif 2.3 :

- **Exercice 34** (package `reservation`) : interface `Reservable` avec les méthodes `reserver(Periode p)` et `estLibre(Periode p)`.
- **Exercice 35** (package `conflit`) : une classe `Colis` qui implémente `Payable` et `Taxable`, deux interfaces ayant chacune une méthode par défaut `double montant()`. Le conflit est résolu en redéfinissant `montant()` dans `Colis`.

## Diagramme de classes

![Diagramme de classes du TP2.3](diagramme-classes.png)
