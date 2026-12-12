# Projet Info2A — jeu de plateau en console

[![Compilation](https://github.com/Majinzizou/L1-Info2A-Jeu-Console/actions/workflows/ci.yml/badge.svg)](https://github.com/Majinzizou/L1-Info2A-Jeu-Console/actions/workflows/ci.yml)

Jeu en **Java** joué dans le terminal, réalisé pour le projet d'**Info2A**
(Licence Informatique-Électronique 1re année, Université de Bourgogne, 2024-2025).

## Le jeu

Le joueur (`J`) commence au centre d'un plateau de salles. À chaque tour il se déplace d'une
salle, puis tous les adversaires bougent à leur tour. Il faut neutraliser tous les adversaires
en accumulant le plus d'énergie possible dans le **collecteur**, qui sert de score.

<p align="center">
  <img src="docs/captures/partie.png" width="520" alt="Une partie dans le terminal : un combat gagné puis un combat perdu">
</p>

### Règles

- **Énergie** : chaque déplacement coûte 1 point d'énergie (au maximum 100). À 0, la partie est perdue.
- **Force** : `énergie × inertie`. L'inertie du joueur vaut 5 ; celle des adversaires est tirée au hasard entre 2 et 9.
- **Combat** : en entrant dans la salle d'un adversaire, la force la plus grande l'emporte
  (égalité au profit du joueur). Un adversaire vaincu disparaît et son énergie part dans le
  collecteur ; un combat perdu met l'énergie du joueur à 0.
- **Bidons** (`B`) : en entrant dans une salle qui en contient un, on choisit combien d'énergie y prélever.
- **Transfert** : la commande `energie` envoie de l'énergie du joueur vers le collecteur
  (il faut toujours garder au moins 1 point).

### Les adversaires

| Lettre | Type | Comportement |
| :---: | --- | --- |
| `D` | Déterminé | fonce vers le joueur s'il est plus fort que lui, s'enfuit sinon |
| `I` | Intelligent | même logique, mais contourne les bords du plateau au lieu de rester bloqué |
| `V` | Velléitaire | s'approche 6 fois sur 10, s'éloigne sinon, et reste parfois sur place |

Chaque déplacement d'un adversaire lui coûte aussi 1 point d'énergie : à 0, il ne bouge plus.

### Niveaux de difficulté

| Niveau | Plateau | Énergie du joueur | Adversaires | Bidons | Énergie des adversaires |
| --- | :---: | :---: | :---: | :---: | :---: |
| Facile | 5 × 5 | 15 | 2 | 4 | 5 |
| Normal | 5 × 5 | 10 | 3 | 3 | 8 |
| Difficile | 7 × 7 | 8 | 5 | 2 | 10 |

Commandes : `haut`, `bas`, `gauche`, `droite`, `energie`, `quitter`.

## Lancer le projet

**Sans rien compiler** : télécharger `Jeu-Console.jar` dans les [Releases](https://github.com/Majinzizou/L1-Info2A-Jeu-Console/releases/latest),
puis dans un terminal (Java 17 ou plus récent) :

```bash
java -jar Jeu-Console.jar
```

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
| `Plateau`, `Salle` | grille de salles, placement aléatoire et déplacement des éléments |
| `Personnage`, `Joueur` | énergie, inertie, déplacements et combats |
| `Adversaire` + 3 sous-classes | comportement de chaque type d'adversaire |
| `Bidon`, `Reservoir`, `Collecteur` | gestion de l'énergie |
| `Lire` | lecture des saisies clavier |
