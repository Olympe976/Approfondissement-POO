# TP 2.4 : Gestion des contrats de location

Séquence 2, Objectif 2.4 : Modéliser les relations entre les classes.

## Énoncé

1. Dessiner le diagramme de classes de `Bien`, `Locataire`, `Contrat`, `Paiement` et `Quittance` avec les relations et les multiplicités.
2. Écrire `Bien` (code, adresse, loyer) et `Locataire` (nom) comme classes indépendantes.
3. Écrire la classe `Contrat` : il associe un `Bien` et un `Locataire` et débute à une date.
4. Mettre les paiements en composition dans `Contrat` : `enregistrerPaiement(date, montant)` crée le paiement, `totalPaye()` additionne, la liste est protégée.
5. Écrire `Quittance.generer(Contrat, Paiement)` : une simple dépendance qui renvoie un texte représentant une quittance contenant le nom du locataire, le montant, la date et l'adresse du bien.
6. Tester avec un contrat et deux paiements, puis vérifier qu'on ne peut pas vider la liste des paiements depuis l'extérieur.

Le dossier contient aussi les exemples du cours et une activité de l'Objectif 2.4 :

- **Exemples du cours** (`Demo`, packages `enseignement`, `facturation` et `impression`) : agrégation `Promotion` / `Etudiant`, association `Enseignant` / `Cours`, composition `Facture` / lignes et dépendance `Imprimeur`.
- **Implémentation d'une relation de composition** (package `commande`) : `Commande` et ses lignes, avec refus d'une quantité ≤ 0 et une liste de lignes non modifiable depuis l'extérieur.
- **Pile des entiers** (package `pile`) : pile chaînée avec une classe interne `Maillon`.

## Diagramme de classes

![Diagramme de classes de la location](diagramme-location.png)

Diagramme de l'activité Enseignant, Cours et Promotion :

![Diagramme de classes de l'enseignement](diagramme-enseignement.png)

## Résultat attendu

Sortie de `DemoLocation` :

```
Contrat: 
	dateDebut = 2026-01-01
	bien = B001 : Liberté 6, Dakar (250000.0 FCFA/mois)
	locataire = Awa Diop
	totalPaye = 500000.0
	Paiement: date : 2026-01-05, montant = 250000.0
	Paiement: date : 2026-02-05, montant = 250000.0
QUITTANCE DE LOYER
Locataire : Awa Diop
Bien : Liberté 6, Dakar
Loyer : 250000 FCFA
Date du paiement : 2026-02-05

getPaiements().clear() refusé : liste protégée
```
