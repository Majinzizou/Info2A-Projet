public class Collecteur {
    private int energie;

    public Collecteur() {
        this.energie = 0;
    }

    public int getEnergieTotal() {
        return energie;
    }

    public void remplir(int valeur) {
        if (valeur > 0) {
            this.energie += valeur;
        }
    }

    public void transfererVers(Reservoir destination, int quantite) {
        quantite = Math.min(quantite, this.energie);
        if (quantite > 0) {
            destination.ajouterEnergie(quantite);
            this.energie -= quantite;
        }
    }

    @Override
    public String toString() {
        return "C";
    }
}