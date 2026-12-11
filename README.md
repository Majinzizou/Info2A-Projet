# Projet Info2A — jeu de plateau en console

Jeu en **Java** joué dans le terminal, réalisé pour le projet d'**Info2A**
(Université de Bourgogne, 2024-2025).

## Le jeu

Le joueur commence au centre d'un plateau de salles. Il se déplace, ramasse des
bidons d'énergie et affronte des adversaires : à chaque combat, la force
(énergie × inertie) la plus élevée l'emporte. L'énergie gagnée peut être transférée
au collecteur, qui sert de score.

- 3 niveaux de difficulté (taille du plateau, énergie de départ, nombre d'adversaires et de bidons) ;
- 3 types d'adversaires :
  - **Déterminé** : fonce sur le joueur s'il est plus fort, fuit sinon ;
  - **Intelligent** : même logique, mais contourne les bords du plateau ;
  - **Velléitaire** : se déplace de façon en partie aléatoire.

La partie se termine quand le joueur n'a plus d'énergie ou quand tous les adversaires
sont neutralisés.

Commandes : `haut`, `bas`, `gauche`, `droite`, `energie`, `quitter`.

## Lancer le projet

**Maven** (Java 17) :

```bash
mvn compile exec:java
```

**Sans Maven** :

```bash
javac -d out src/main/java/*.java
java -cp out Jeu
```

**NetBeans** : ouvrir le dossier comme projet Maven puis *Run*.

## Organisation

| Classe | Rôle |
| --- | --- |
| `Jeu` | point d'entrée, boucle de jeu et niveaux de difficulté |
| `Plateau`, `Salle` | grille de salles et placement des éléments |
| `Personnage`, `Joueur` | énergie, inertie, déplacements et combats |
| `Adversaire` + 3 sous-classes | comportements des adversaires |
| `Bidon`, `Reservoir`, `Collecteur` | gestion de l'énergie |
| `Lire` | lecture des saisies clavier |
