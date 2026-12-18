\# Inventaire Legacy — TP06



\## Auteurs



\- Chloé SAINZELLE — CSainz44

\- Jules PINEAU VERGRACHT — Julesrobotics



\## Présentation



Inventaire Legacy est un projet Java permettant de gérer

un panier et un stock de produits.



Ce projet a été repris dans le cadre du TP06 du module

CI/CD, Git, GitHub Actions et Docker.



\## Fonctionnalités



\- Gestion d'un panier.

\- Calcul du montant total TTC.

\- Arrondi du montant TTC au centime.

\- Gestion des entrées et sorties de stock.

\- Vérification des quantités disponibles.

\- Refus des quantités négatives et nulles.

\- Tests automatisés.



\## Prérequis



\- Git.

\- Java JDK 17 ou supérieur.



\## Installation



Cloner le dépôt :



```bash

git clone https://github.com/CSainz44/TP06-SAINZELLE\_PINEAU.git

cd TP06-SAINZELLE\_PINEAU

```



\## Configuration



Si nécessaire, créer un fichier .env local à partir

du modèle .env.example :



```bash

cp .env.example .env

```



Ne jamais publier le fichier .env ni ses valeurs

confidentielles.



Le programme Java actuel ne nécessite pas de secret

pour être compilé et exécuté.



\## Compilation



```bash

javac -d target/classes src/\*.java

```



\## Exécution



```bash

java -cp target/classes Panier

```



\## Tests automatisés



Compiler les sources et les tests :



```bash

javac -d target/test-classes src/\*.java tests/\*.java

```



Exécuter les tests :



```bash

java -cp target/test-classes StockTest

java -cp target/test-classes PanierTest

```



Consulter \[la documentation des tests](tests/README.md)

pour obtenir davantage d'informations.



\## Structure du projet



\- src/ : code source Java.

\- tests/ : tests automatisés.

\- target/ : fichiers générés lors de la compilation.

\- AUDIT.md : audit initial du dépôt.

\- CONTRIBUTING.md : règles de contribution.

\- journal.md : suivi des décisions et des conflits.

\- .env.example : modèle de configuration.

\- LICENSE : licence du projet.



\## Contribution



Les règles de contribution sont disponibles dans

\[CONTRIBUTING.md](CONTRIBUTING.md).



Les modifications de la branche main doivent passer

par une Pull Request approuvée.



\## Licence



Ce projet est distribué sous licence MIT.



Consulter le fichier \[LICENSE](LICENSE).

