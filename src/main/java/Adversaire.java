public abstract class Adversaire extends Personnage {
    public Adversaire(int energie, int inertie, int posX, int posY) {
        super(energie, inertie, posX, posY);
    }

    public abstract void deplacerVersOuLoin(Joueur joueur, Plateau plateau);

    protected int calculerSigne(int valeur) {
        if (valeur > 0) {
            return 1;
        } else if (valeur < 0) {
            return -1;
        } else {
            return 0;
        }
    }

    @Override
    public void deplacer(Plateau plateau, String direction) {
    }
}