public class Jeu {
    private static int adversairesNeutralises = 0;
    private static Collecteur collecteur;
    private static Plateau plateau;
    private static Joueur joueur;

    public static void main(String[] args) {
        initialiserJeu();
        jeu();
    }

 private static void initialiserJeu() {
    System.out.println("Niveaux de difficulté :");
    System.out.println("1 - Facile");
    System.out.println("2 - Normal");
    System.out.println("3 - Difficile");
    System.out.print("Choix : ");
    int niveau = Lire.i();

    int taille = 5;
    int energieJoueur = 10;
    int nbAdversaires = 3;
    int nbBidons = 3;

    switch (niveau) {
        case 1: // Facile
            taille = 5;
            energieJoueur = 15;
            nbAdversaires = 2;
            nbBidons = 4;
            break;
        case 2: // Normal
            taille = 5;
            energieJoueur = 10;
            nbAdversaires = 3;
            nbBidons = 3;
            break;
        case 3: // Difficile
            taille = 7;
            energieJoueur = 8;
            nbAdversaires = 5;
            nbBidons = 2;
            break;
        default:
            System.out.println("Choix invalide. Niveau par défaut : Normal");
            niveau = 2;
            taille = 5;
            energieJoueur = 10;
            nbAdversaires = 3;
            nbBidons = 3;
            break;
    }

    collecteur = new Collecteur();
    plateau = new Plateau(taille, taille);
    int centre = taille / 2;
    joueur = new Joueur(energieJoueur, 5, centre, centre, collecteur);
    plateau.placerPersonnage(joueur, centre, centre);

    placerElements(nbAdversaires, nbBidons, niveau);
}


    private static void placerElements(int nbAdversaires, int nbBidons, int niveau) {
        // Placer les adversaires
        for (int i = 0; i < nbAdversaires; i++) {
            Adversaire adversaire = genererAdversaire(niveau);
            plateau.placerAleatoire(adversaire);
        }

        // Placer les bidons
        for (int i = 0; i < nbBidons; i++) {
            plateau.placerAleatoire(new Bidon(10));
        }
    }

    private static Adversaire genererAdversaire(int niveau) {
        int energie = (niveau == 3) ? 10 : (niveau == 2) ? 8 : 5;
        int inertie = (int) (Math.random() * 8) + 2; // Entre 2 et 9
        
        int type = (int) (Math.random() * 3);
        switch (type) {
            case 0: return new AdversaireDetermine(energie, inertie, 0, 0);
            case 1: return new AdversaireIntelligent(energie, inertie, 0, 0);
            default: return new AdversaireVelleitaire(energie, inertie, 0, 0);
        }
    }

private static void jeu() {
    while (true) {
        afficherEtatJeu();

       
        System.out.println("\nCommandes disponibles :");
        System.out.println("- haut/bas/gauche/droite : se déplacer");
        System.out.println("- energie : transférer de l'énergie au collecteur");
        System.out.println("- quitter : arrêter le jeu");
        System.out.print("Votre choix : ");

        
        String commande = Lire.S();

        if ("quitter".equals(commande)) {
            System.out.println("Partie terminée. Score final : " + collecteur.getEnergieTotal());
            break;
        }

        traiterCommande(commande);

        if (verifierFinJeu()) {
            break;
        }
    }
}


    private static void afficherEtatJeu() {
        System.out.println("\n=== État du jeu ===");
        plateau.afficher();
        System.out.println("Energie joueur: " + joueur.getEnergie());
        System.out.println("Energie collecteur: " + collecteur.getEnergieTotal());
        System.out.println("Adversaires neutralisés: " + adversairesNeutralises);
    }

    private static String lireCommande() {
    System.out.println("\nCommandes disponibles :");
    System.out.println("- haut/bas/gauche/droite : se déplacer");
    System.out.println("- energie : transférer de l'énergie au collecteur");
    System.out.println("- quitter : arrêter le jeu");
    System.out.print("Votre choix : ");
    return Lire.S(); 
}


    private static void traiterCommande(String commande) {
        switch (commande) {
            case "haut":
            case "bas":
            case "gauche":
            case "droite":
                joueur.deplacer(plateau, commande);
                plateau.deplacerAdversaires(joueur);
                break;
                
            case "energie":
                System.out.print("Quantité à transférer : ");
                int quantite = Lire.i();
                joueur.transfererEnergie(quantite);
                break;
                
            default:
                System.out.println("Commande non reconnue");
        }
    }

    private static boolean verifierFinJeu() {
        if (joueur.getEnergie() <= 0) {
            System.out.println("Vous avez été neutralisé ! Partie terminée.");
            return true;
        }
        
        if (plateau.getNombreAdversaires() == 0) {
            System.out.println("Félicitations ! Vous avez neutralisé tous les adversaires.");
            System.out.println("Score final : " + collecteur.getEnergieTotal());
            return true;
        }
        
        return false;
    }

    public static void incrementerAdversairesNeutralises() {
        adversairesNeutralises++;
    }
}
