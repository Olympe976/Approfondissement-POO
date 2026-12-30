# TP 3.1 : Gestion des comptes bancaires

Séquence 3, Objectif 3.1 : Gérer les exceptions.

## Énoncé

1. Reprendre les classes `SoldeInsuffisantException`, `Compte`, `Ressource` et `Demo` vues dans le cours et vérifier les sorties.
2. Ajouter dans la classe `Compte` la méthode `deposer(double montant)` qui ajoute un montant au solde du compte. Il faudra lever l'exception `IllegalArgumentException` si le montant à déposer est négatif ou nul.
3. Ajouter dans la classe `Compte` la méthode `virer(Compte destination, double montant)` qui retire sur un compte et dépose sur l'autre. Si le retrait échoue, le dépôt ne doit pas être fait.
4. Écrire une classe d'exception contrôlée `CompteInconnuException` qui affiche le message indiquant que le compte est inconnu en précisant le numéro de compte.
5. Écrire une classe `Banque` permettant de contenir plusieurs comptes bancaires.
6. Ajouter dans la classe `Banque` la méthode `ajouter()` qui lit les informations d'un compte, crée ce compte et l'ajoute dans la banque.
7. Ajouter dans la classe `Banque` la méthode `trouver(String numero)` qui recherche un compte et le retourne. Si le compte n'existe pas, la méthode lève l'exception `CompteInconnuException`.
8. Écrire une classe `Menu` qui affiche le menu console ci-dessous, lit le choix jusqu'à ce qu'il soit correct et le retourne :

```
MENU
1- Ajouter compte
2- Créditer un compte
3- Retirer de l'argent d'un compte
4- Virer d'un compte à un autre
0- Quitter
Faites votre choix :
```

L'application console complète se lance avec `AppBanque` (package `banque`).

Le dossier contient aussi des activités de l'Objectif 3.1 :

- **Écriture et utilisation d'une classe d'exception** (package `notes`) : exception contrôlée `NoteInvalideException`, méthode `enregistrerNote(double note)` et saisie d'une note jusqu'à obtenir une valeur comprise entre 0 et 20.
- **Erreurs de compilation suite aux captures d'exceptions** (package `lecture`) : `TestCatch`, version corrigée où `IOException` est capturée avant `Exception`.
- **Exemple du cours** (package `ressource`) : `Ressource` implémente `AutoCloseable`, utilisée dans un try-with-resources.

## Résultat attendu

Sortie de `DemoBanque` pour le virement :

```
Virement de 2000.0
Avant : source = 5000.0, destination = 1000.0
Virement effectué
Après : source = 3000.0, destination = 3000.0

Virement de 10000.0
Avant : source = 3000.0, destination = 3000.0
Erreur : Solde insuffisant, il manque 7000.0
Après : source = 3000.0, destination = 3000.0
```

Le second virement échoue au retrait : aucun dépôt n'est fait et les soldes restent inchangés.
