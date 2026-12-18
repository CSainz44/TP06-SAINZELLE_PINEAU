\# Retour d'expérience — TP06



\*\*Auteur :\*\* Jules Pineau Vergracht



\## 1. Mes contributions



Durant ce TP, j'ai participé à la reprise, à l'organisation et à la correction du dépôt inventaire-legacy.



J'ai notamment réalisé les tâches suivantes :



\- Création du milestone v1.0.0.

\- Création des 11 issues.

\- Création et configuration du Kanban.

\- Configuration des automatisations du Kanban.

\- Vérification de la protection de la branche main.

\- Suppression des fichiers compilés versionnés.

\- Suppression des fichiers de sauvegarde.

\- Suppression des notes de développement obsolètes.

\- Correction de la validation des quantités du stock.

\- Création de 13 tests automatisés en Java.

\- Analyse et prédiction du conflit entre les branches arrondi et nouvelle-tva.

\- Resolution du conflit entre les branches arrondi et nouvelle-tva.

\- Integration de la TVA a 5,5 % avec un arrondi au centime.

\- Adaptation et validation des 13 tests automatises.

\- Documentation de la resolution du conflit dans journal.md.

\- Preparation du CHANGELOG de la version v1.0.0.



\## 2. Preuves de mes contributions



| Issue | Pull Request | Contribution |

|---|---|---|

| #1 | #12 | Suppression des fichiers compilés |

| #2 | #13 | Suppression des fichiers de sauvegarde |

| #3 | #14 | Suppression des notes obsolètes |

| #4 | #15 | Validation des quantités |

| #6 | #16 | Création des tests automatisés |

| #7 et #8 | #17 | Prédiction du conflit |

| #7 | #18 | Intégration de l'arrondi, en attente de fusion |

| #8 | #19 | Resolution du conflit et adaptation des tests |



\## 3. Difficultés rencontrées



\### Approbation des Pull Requests



Nous avons rencontré une difficulté concernant la validation des Pull Requests. Certaines issues avaient été fermées manuellement sans que les Pull Requests correspondantes soient approuvées.



J'ai utilisé GitHub CLI pour identifier le problème et vérifier les approbations. Nous avons ensuite corrigé notre méthode de travail.



\### Gestion du Kanban



Le Kanban étant hébergé sur mon compte GitHub personnel et le dépôt sur celui de ma binôme, nous avons rencontré des difficultés pour associer certaines Pull Requests au projet.



\### Tests automatisés



Les tests du stock ont tous réussi. En revanche, un test du panier a permis de détecter l'absence d'arrondi au centime.



Cette difficulté montre l'intérêt des tests automatisés pour détecter les anomalies avant la livraison d'une version.



\## 4. Compétences acquises



Ce TP m'a permis de mieux comprendre :



\- La gestion collaborative d'un dépôt Git.

\- L'organisation du travail avec les issues et les milestones.

\- La protection d'une branche principale.

\- Le fonctionnement des Pull Requests et des reviews.

\- L'utilisation de GitHub CLI.

\- La création de tests automatisés en Java.

\- L'analyse et l'anticipation des conflits de fusion.



\## 5. Ce que je ferais différemment



Lors d'un prochain projet, je définirais plus tôt les règles de collaboration avec mon binôme.



Je vérifierais également que tous les tests réussissent avant de fusionner une Pull Request.



Enfin, je m'assurerais que les règles métier sont clairement définies avant de modifier le code.



\## 6. Conclusion



À compléter après la résolution du conflit et la livraison de la version v1.0.0.

