public class Plateau {
    private Salle[][] grille;

    public Plateau(int lignes, int colonnes) {
        grille = new Salle[lignes][colonnes];
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                grille[i][j] = new Salle();
            }
        }
    }

    public boolean estValide(int ligne, int colonne) {
        return ligne >= 0 && ligne < grille.length && colonne >= 0 && colonne < grille[0].length;
    }

    public Salle getSalle(int ligne, int colonne) {
        return estValide(ligne, colonne) ? grille[ligne][colonne] : null;
    }

    public void placerPersonnage(Personnage p, int x, int y) {
        if (estValide(x, y)) {
            grille[x][y].setPersonnage(p);
            p.setPosition(x, y);
        }
    }

    public void deplacerPersonnage(Personnage p, int nouvelleX, int nouvelleY) {
        Salle ancienneSalle = getSalle(p.getPosX(), p.getPosY());
        Salle nouvelleSalle = getSalle(nouvelleX, nouvelleY);
        
        if (ancienneSalle != null && nouvelleSalle != null && nouvelleSalle.getPersonnage() == null) {
            ancienneSalle.setPersonnage(null);
            nouvelleSalle.setPersonnage(p);
            p.setPosition(nouvelleX, nouvelleY);
        }
    }

    public void placerAleatoire(Personnage p) {
        int x, y;
        do {
            x = (int)(Math.random() * grille.length);
            y = (int)(Math.random() * grille[0].length);
        } while (!getSalle(x, y).estVide());

        placerPersonnage(p, x, y);
    }

    public void placerAleatoire(Bidon bidon) {
        int x, y;
        do {
            x = (int)(Math.random() * grille.length);
            y = (int)(Math.random() * grille[0].length);
        } while (getSalle(x, y).getBidon() != null);

        getSalle(x, y).setBidon(bidon);
    }

    public void deplacerAdversaires(Joueur joueur) {
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[i].length; j++) {
                Personnage p = grille[i][j].getPersonnage();
                if (p instanceof Adversaire) {
                    ((Adversaire)p).deplacerVersOuLoin(joueur, this);
                }
            }
        }
    }

    public int getNombreAdversaires() {
        int cmpt = 0;
        for (Salle[] ligne : grille) {
            for (Salle salle : ligne) {
                if (salle.getPersonnage() instanceof Adversaire) {
                    cmpt++;
                }
            }
        }
        return cmpt;
    }

    public void afficher() {
        // Ligne supérieure
        System.out.print(" ");
        for (int j = 0; j < grille[0].length; j++) {
            System.out.print("---");
        }
        System.out.println();

        // Contenu du plateau
        for (int i = 0; i < grille.length; i++) {
            System.out.print("|");
            for (int j = 0; j < grille[i].length; j++) {
                System.out.print(" " + grille[i][j] + " ");
            }
            System.out.println("|");
        }

        // Ligne inférieure
        System.out.print(" ");
        for (int j = 0; j < grille[0].length; j++) {
            System.out.print("---");
        }
        System.out.println();

        // Légende
        System.out.println("Légende : J = Joueur, D = Adversaire Déterminé");
        System.out.println("          I = Adversaire Intelligent, V = Adversaire Velléitaire");
        System.out.println("          B = Bidon d'énergie, . = Salle vide");
    }
}
