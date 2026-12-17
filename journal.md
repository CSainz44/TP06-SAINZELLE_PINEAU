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