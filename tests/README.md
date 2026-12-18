# Tests automatisés

## Compilation

```bash
javac -d target/test-classes src/*.java tests/*.java
```

## Exécution

```bash
java -cp target/test-classes StockTest
java -cp target/test-classes PanierTest
```

## Tests du stock

- Stock initial vide.
- Entrée valide.
- Sortie valide.
- Refus d'une entrée négative.
- Refus d'une entrée nulle.
- Refus d'une sortie négative.
- Refus d'une sortie nulle.
- Refus d'une sortie supérieure au stock disponible.
- Vérification de la quantité finale.

## Tests du panier

- Panier vide.
- Ajout d'un produit.
- Ajout de plusieurs produits.
- Arrondi du montant TTC au centime.

Les tests du panier utilisent une TVA de 5,5 %.

## Résultats

- StockTest : 9/9.
- PanierTest : 4/4.
- Total : 13/13.

Tous les tests réussissent après la résolution du conflit
entre les branches arrondi et nouvelle-tva.