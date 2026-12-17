TP06 :
1.hash : f0f969c94db562532a364dd096c9e71b1bf04d0a

## Prediction du conflit

17/12/2026 16:17:30

\### Analyse avant fusion



Les branches `arrondi` et `nouvelle-tva` modifient la même ligne du fichier `src/Panier.java`, dans la méthode `totalTtc()`.



\*\*Version actuelle de main :\*\*



`return total \* 1.20;`



\*\*Branche arrondi :\*\*



`return Math.round(total \* 1.20 \* 100) / 100.0;`



Cette branche permet d'arrondir le montant TTC à deux décimales tout en conservant une TVA de 20 %.



\*\*Branche nouvelle-tva :\*\*



`return total \* 1.055;`



Cette branche modifie le taux de TVA de 20 % à 5,5 %, sans effectuer d'arrondi.



\### Prédiction



Nous prévoyons un conflit lors de la fusion de la deuxième branche, car les deux branches modifient la même ligne de code.



\### Solution envisagée



Nous proposons de conserver les deux modifications : appliquer une TVA de 5,5 % et arrondir le montant TTC au centime.



`return Math.round(total \* 1.055 \* 100) / 100.0;`



Cette solution reste à confirmer auprès du commanditaire avant la résolution définitive du conflit.

