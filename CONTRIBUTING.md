Guide de contribution



1\. Nommage des branches



Chaque nouvelle fonctionnalité ou correction doit être développée sur une branche dédiée.



Conventions utilisées :



\- feature/nom-fonctionnalite : ajout d'une fonctionnalité.

\- fix/nom-correction : correction d'un bug.

\- docs/nom-documentation : modification de la documentation.

\- test/nom-test : ajout ou modification de tests.



Exemples :



\- feature/gestion-stock

\- fix/calcul-tva

\- docs/readme





2\. Format des messages de commit



Les messages doivent être clairs, courts et descriptifs.



Convention : type: description



Types autorisés :

\- feat : nouvelle fonctionnalité.

\- fix : correction d'un bug.

\- docs : documentation.

\- test : ajout ou modification de tests.

\- refactor : amélioration du code sans changement fonctionnel.

\- chore : maintenance du projet.



Exemples :

\- feat: add stock management

\- fix: correct VAT calculation

\- docs: update README





3\. Règles des Pull Requests



Avant de proposer une Pull Request :



1\. Vérifier que le code compile correctement.

2\. Exécuter les tests disponibles.

3\. Vérifier que les modifications ne contiennent aucun secret.

4\. Mettre à jour la documentation si nécessaire.

5\. Utiliser un titre clair et une description expliquant les modifications.



Chaque Pull Request doit être relue et validée par au moins un autre contributeur avant sa fusion dans main.



Les conflits doivent être résolus avant la fusion.





4\. Bonnes pratiques



\- Ne jamais versionner de fichiers sensibles (.env, clés API, mots de passe).

\- Ne pas versionner les fichiers compilés ou temporaires.

\- Privilégier des modifications ciblées.

\- Respecter les conventions de nommage et de commits.

