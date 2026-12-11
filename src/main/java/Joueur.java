public class Joueur extends Personnage {
    private Collecteur collecteur;

    public Joueur(int energie, int inertie, int posX, int posY, Collecteur collecteur) {
        super(energie, inertie, posX, posY);
        this.collecteur = collecteur;
    }

    @Override
    public void deplacer(Plateau plateau, String direction) {
        if (energie <= 0) return;

        int nouvelleX = posX;
        int nouvelleY = posY;

        switch (direction.toLowerCase()) {
            case "haut": nouvelleX--; break;
            case "bas": nouvelleX++; break;
            case "gauche": nouvelleY--; break;
            case "droite": nouvelleY++; break;
            default: return;
        }

        if (plateau.estValide(nouvelleX, nouvelleY)) {
            Salle destination = plateau.getSalle(nouvelleX, nouvelleY);
            
            if (destination.getPersonnage() instanceof Adversaire) {
                combattre((Adversaire) destination.getPersonnage(), plateau);
            } else if (destination.getPersonnage() == null) {
                plateau.deplacerPersonnage(this, nouvelleX, nouvelleY);
                this.energie--;
                
                if (destination.getBidon() != null) {
                    interagirAvecBidon(destination.getBidon(), destination);
                }
            }
        }
    }

    private void combattre(Adversaire adversaire, Plateau plateau) {
        System.out.println("Combat contre un adversaire !");
        System.out.println("Votre force: " + this.getForce());
        System.out.println("Force adversaire: " + adversaire.getForce());

        if (this.getForce() >= adversaire.getForce()) {
            System.out.println("Vous avez gagné le combat !");
            collecteur.remplir(adversaire.getEnergie());
            plateau.getSalle(adversaire.getPosX(), adversaire.getPosY()).setPersonnage(null);
            Jeu.incrementerAdversairesNeutralises();
        } else {
            System.out.println("Vous avez perdu le combat !");
            this.energie = 0;
        }
    }

    private void interagirAvecBidon(Bidon bidon, Salle salleContenantBidon) {
    System.out.println("Bidon trouvé ! Energie disponible: " + bidon.getEnergie());
    System.out.print("Quantité à prélever : ");
    int quantite = Lire.i();
    
    quantite = Math.min(quantite, bidon.getEnergie());
    quantite = Math.min(quantite, 100 - this.energie);
    
    if (quantite > 0) {
        bidon.retirerEnergie(quantite);
        this.energie += quantite;
        System.out.println("Vous avez récupéré " + quantite + " points d'énergie.");
        salleContenantBidon.setBidon(null);
    }
}


public void transfererEnergie(int quantite) {
    if (quantite >= this.energie) {
        if (this.energie <= 1) {
            System.out.println("Transfert impossible : il faut garder au moins 1 point d'énergie.");
            return;
        }
        quantite = this.energie - 1;
        System.out.println("Transfert limité à " + quantite + " pour conserver 1 point d'énergie.");
        System.out.println("Hé ho, faut pas tout donner non plus ! Même les super-héros gardent un peu d'énergie pour rentrer chez eux !");
    }

    if (quantite > 0) {
        this.energie -= quantite;
        collecteur.remplir(quantite);
        System.out.println(quantite + " points transférés au collecteur.");
    } else {
        System.out.println("Transfert annulé.");
    }
}



    @Override
    public String toString() {
        return "J";
    }
}