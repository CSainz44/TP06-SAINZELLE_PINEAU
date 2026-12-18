# TP06 - Journal

## 1. Creation du depot

Hash initial : f0f969c94db562532a364dd096c9e71b1bf04d0a

## 2. Prediction du conflit

Date : 17/12/2026 16:17:30

### Analyse avant fusion

Les branches arrondi et nouvelle-tva modifient la meme ligne
du fichier src/Panier.java, dans la methode totalTtc().

**Version actuelle de main :**

`return total * 1.20;`

**Branche arrondi :**

`return Math.round(total * 1.20 * 100) / 100.0;`

Cette branche arrondit le montant TTC au centime
en conservant une TVA de 20 %.

**Branche nouvelle-tva :**

`return total * 1.055;`

Cette branche applique une TVA de 5,5 % sans arrondi.

### Prediction

Nous prevoyons un conflit lors de la fusion de la deuxieme
branche, car les deux branches modifient la meme ligne.

### Solution envisagee

Nous proposons de conserver les deux modifications :
une TVA de 5,5 % et un arrondi au centime.

`return Math.round(total * 1.055 * 100) / 100.0;`

Cette solution reste a confirmer aupres du commanditaire.

## Résolution du conflit de fusion — 18/12/2026

La fusion de main dans nouvelle-tva a provoqué un conflit
dans le fichier src/Panier.java, comme prévu.

### Analyse

- La branche arrondi applique un arrondi au centime
  avec une TVA de 20 %.
- La branche nouvelle-tva applique une TVA de 5,5 %
  sans arrondi.

### Résolution retenue

Nous avons combiné les deux modifications :

    return Math.round(total * 1.055 * 100) / 100.0;

Cette solution conserve le nouveau taux de TVA
et l'arrondi du montant TTC au centime.

### Vérifications

- Compilation Java réussie.
- Montant TTC de 15,50 euros HT : 16,35 euros.
- Adaptation des tests au nouveau taux de TVA.
- Tests du stock : 9/9.
- Tests du panier : 4/4.
- Total : 13/13 tests réussis.

La prédiction du conflit est confirmée.