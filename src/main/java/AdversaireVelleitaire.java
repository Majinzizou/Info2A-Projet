public class AdversaireVelleitaire extends Adversaire {
    public AdversaireVelleitaire(int energie, int inertie, int posX, int posY) {
        super(energie, inertie, posX, posY);
    }

    @Override
    public void deplacerVersOuLoin(Joueur joueur, Plateau plateau) {
        if (energie <= 0) return;

        int deltaX = joueur.getPosX() - posX;
        int deltaY = joueur.getPosY() - posY;
        
        boolean approche = Math.random() < 0.6;
        int nouvelleX = posX + (approche ? calculerSigne(deltaX) : -calculerSigne(deltaX));
        int nouvelleY = posY + (approche ? calculerSigne(deltaY) : -calculerSigne(deltaY));
        
        
        if (Math.random() < 0.2) {
            nouvelleX = posX;
            nouvelleY = posY;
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
        return "V";
    }
}