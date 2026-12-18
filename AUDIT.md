AUDIT de l'Inventaire Legacy

Niveau Sécurité :

Première erreur : Secret présent dans l'historique Git
Dans le fichier .env

Problème : une clé API de paiement (`PAIEMENT_API_KEY`) a été enregistrée dans le dépôt Git.
--> une personne ayant accès au dépôt peut récupérer cette clé. Même si le fichier est supprimé dans un commit, sa valeur reste accessible dans les anciens commits.

Correction : supprimer le secret de l'ensemble de l'historique Git avec un outil de réécriture d'historique, ajouter .env au .gitignore (que l'on doit créer car il est absent) et créer un .env.example sans valeur secrète.

-----------------------------------------------------------------------------------------------
-----------------------------------------------------------------------------------------------

Au niveau organisation du dépôt

Deuxième erreur : Fichier compilé versionné
Dans target/Panier.class

Problème : un fichier compilé est présent dans le dépôt.
--> les fichiers compilés sont générés automatiquement et ne doivent pas être versionnés. Ils peuvent être obsolètes et compliquer la maintenance.

Correction : retirer ce fichier du suivi Git et ajouter target/ et *.class au .gitignore (que l'on doit creer).

------------------------------------------------------------------------------------------------

Erreur 3 : Fichier de sauvegarde versionné

Dans src/Panier.java.bak

Problème : une copie de sauvegarde du code source est présente dans le dépôt.
--> elle crée des doublons et peut provoquer des confusions sur la version réellement utilisée.

Correction : supprimer ce fichier du suivi Git et éviter de versionner les fichiers de sauvegarde.

--------------------------------------------------------------------------------------------------

Erreur 4 : Absence de documentation

Dans la racine du projet

Problème : absence de README.md.
-->les utilisateurs ne disposent pas d'informations sur le fonctionnement, l'installation et l'utilisation du projet.

Correction : créer un README.md présentant le projet, ses prérequis et les instructions d'utilisation.

------------------------------------------------------------------------------------------------
Erreur 5 : Absence de règles de contribution

Dans la racine du projet

Problème : absence de CONTRIBUTING.md.
--> aucune convention commune n'encadre les branches, les commits et les Pull Requests.

Correction : créer un CONTRIBUTING.md définissant les conventions de nommage, le format des commits et les règles de Pull Request.

------------------------------------------------------------------------------------------------

Erreur 6 — Absence de .gitignore
Dans racine du projet

Problème : aucun fichier .gitignore n'empêche l'ajout de fichiers temporaires, compilés ou sensibles.
--> des fichiers inutiles ou confidentiels peuvent être accidentellement versionnés.

Correction : créer un .gitignore excluant notamment les fichiers .class, le dossier target/, les fichiers .env et les fichiers de sauvegarde.

-------------------------------------------------------------------------------------------------
-------------------------------------------------------------------------------------------------

Au niveau de la Gestion de Git

Erreur 7 : Identités Git incohérentes

Dans l'historique des commits

Problème : le même développeur (Marc Durand) utilise deux adresses e-mail différentes.
--> cela peut fragmenter l'historique des contributions et compliquer l'identification des auteurs.

Correction : Faire mail.map pour fusionner les deux identités de Marc Durant

-------------------------------------------------------------------------------------------------

Erreur 8 : Messages de commit imprécis
Dans l'historique Git

Problème : plusieurs messages de commit sont trop vagues : « fix », « modifs », « final », « ça marche ??? ».
--> ils ne permettent pas de comprendre rapidement les modifications effectuées.

Correction : adopter une convention de commits claire, par exemple Conventional Commits (feat:, fix:, docs:, etc.).

--------------------------------------------------------------------------------------------------

Errreur 9 : Branche de test non intégrée

Dans la branche test-marc

Problème : une branche de test semble abandonnée et contient une modification qui n'a pas été intégrée à main.
--> les branches inutilisées compliquent la compréhension et le suivi du dépôt.

Correction : examiner son contenu, décider si la modification doit être conservée puis supprimer la branche si elle n'est plus nécessaire.

--------------------------------------------------------------------------------------------------

Erreur 10 : Modifications concurrentes

Dans branches nouvelle-tva et arrondi

Problème : deux branches modifient la même ligne de la méthode totalTtc() avec des objectifs différents.
--> leur fusion peut provoquer un conflit Git qui nécessite une résolution manuelle.

Correction : examiner les deux modifications, choisir le comportement attendu et résoudre le conflit avant la fusion.

----------------------------------------------------------------------------------------------------
Erreur 11 : Notes de développement dans le dépôt
Dans notes.txt

Problème : présence de notes de travail temporaires indiquant des tâches encore à réaliser.
--> ces notes ne constituent pas une documentation structurée et peuvent devenir obsolètes.

Correction : déplacer les tâches utiles dans un système de suivi (Issues) et supprimer le fichier s'il n'est plus nécessaire.

-------------------------------------------------------------------------------------------------------
-------------------------------------------------------------------------------------------------------

4.Qualité du code

Erreur  Absence de validation des quantités

Dans src/Stock.java, méthodes entrer() et sortir()

Problème : les méthodes acceptent des quantités négatives.
--> cela peut entraîner des incohérences dans les quantités disponibles.

Correction : vérifier que les quantités sont strictement positives avant toute opération.

----------------------------------------------------------------------------------------------------
Erreur 13 : Gestion des montants financiers
Dans src/Panier.java, attribut total et méthode totalTtc()

Problème : utilisation du type double pour représenter des montants financiers.
--> les nombres flottants peuvent entraîner des imprécisions dans les calculs monétaires.

Correction :utiliser BigDecimal pour les calculs financiers et définir explicitement les règles d'arrondi.

----------------------------------------------------------------------------------------------------

Erreur 14 : Taux de TVA codé en dur
Dans src/Panier.java, méthode totalTtc()

Problème : le taux de TVA est directement inscrit dans le calcul.
--> une modification du taux nécessite de modifier le code source et de recompiler l'application.

Correction: rendre le taux configurable et documenter les règles de calcul.

----------------------------------------------------------------------------------------------------------

Erreur 15 : Absence de tests automatisés
Dans projet global

Problème : aucun test automatisé n'est présent dans le dépôt.
--> les modifications peuvent introduire des régressions sans être détectées.

Correction : mettre en place des tests unitaires pour les fonctionnalités du panier et de la gestion du stock.

-----------------------------------------------------------------------------------------------------------------
-----------------------------------------------------------------------------------------------------------------

Au niveau de la publication du dépôt

Si le dépôt avait déjà été public, il aurait fallu :
- Révoquer immédiatement la clé API compromise et en générer une nouvelle.
- Vérifier les journaux d'accès et les éventuelles utilisations frauduleuses.
- Réécrire l'historique Git pour supprimer définitivement le secret des commits accessibles.
- Prévenir les collaborateurs et leur demander de récupérer un historique propre.
- Vérifier les éventuels forks, clones et copies du dépôt, car la réécriture de l'historique ne supprime pas les copies déjà récupérées.