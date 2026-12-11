public class AdversaireIntelligent extends Adversaire {
    public AdversaireIntelligent(int energie, int inertie, int posX, int posY) {
        super(energie, inertie, posX, posY);
    }

    @Override
    public void deplacerVersOuLoin(Joueur joueur, Plateau plateau) {
        if (energie <= 0) return;

        int deltaX = joueur.getPosX() - posX;
        int deltaY = joueur.getPosY() - posY;
        
        boolean plusFort = this.getForce() > joueur.getForce();
        int nouvelleX = posX + (plusFort ? calculerSigne(deltaX) : -calculerSigne(deltaX));
        int nouvelleY = posY + (plusFort ? calculerSigne(deltaY) : -calculerSigne(deltaY));
        
        
        if (!plateau.estValide(nouvelleX, nouvelleY)) { 
            
            if (Math.abs(deltaX) > Math.abs(deltaY)) {
                nouvelleX = posX + (plusFort ? calculerSigne(deltaX) : -calculerSigne(deltaX));
                nouvelleY = posY;
            } else {
                nouvelleX = posX;
                nouvelleY = posY + (plusFort ? calculerSigne(deltaY) : -calculerSigne(deltaY));
            }
        }

        if (plateau.estValide(nouvelleX, nouvelleY)) {
            Salle destination = plateau.getSalle(nouvelleX, nouvelleY);
            if (destination.getPersonnage() == null) {
                plateau.deplacerPersonnage(this, nouvelleX, nouvelleY);
                this.energie--;
            }
        }
    }

    @Override
    public String toString() {
        return "I";
    }
}
