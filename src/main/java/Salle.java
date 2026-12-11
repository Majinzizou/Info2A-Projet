public class Salle {
    private Personnage personnage;
    private Bidon bidon;

    public Salle() {
        this.personnage = null;
        this.bidon = null;
    }

    public Personnage getPersonnage() { return personnage; }
    public void setPersonnage(Personnage p) { this.personnage = p; }
    
    public Bidon getBidon() { return bidon; }
    public void setBidon(Bidon b) { this.bidon = b; }
    
    public boolean estVide() {
        return personnage == null && bidon == null;
    }

    @Override
    public String toString() {
        if (personnage != null) return personnage.toString();
        if (bidon != null) return bidon.toString();
        return ".";
    }
}