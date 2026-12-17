\# Tests automatisés



\## Objectif



Vérifier automatiquement le fonctionnement des classes `Stock` et `Panier`, sans dépendance externe.



\## Compilation



Depuis la racine du dépôt :



```bash

javac -d target/test-classes src/\*.java tests/\*.java

```



\## Exécution des tests



\### Tests du stock



```bash

java -cp target/test-classes StockTest

```



\### Tests du panier



```bash

java -cp target/test-classes PanierTest

```



\## Tests réalisés



\- Initialisation du stock.

\- Entrées et sorties de produits.

\- Refus des quantités négatives et nulles.

\- Détection d'un stock insuffisant.

\- Conservation du stock après une opération invalide.

\- Initialisation du panier.

\- Calcul du prix TTC.

\- Arrondi du prix TTC au centime.



\## Résultats actuels



\- Stock : 9 tests réussis sur 9.

\- Panier : 3 tests réussis sur 4.

\- Total : 12 tests réussis sur 13.



Le test de l'arrondi échoue actuellement, car la correction n'a pas encore été intégrée.



Les tests du panier devront être actualisés après la résolution des issues #7 et #8 et la validation des règles métier.

