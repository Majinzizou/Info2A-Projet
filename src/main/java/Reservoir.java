public class Reservoir {
    protected int energie;

    public Reservoir(int energie) {
        this.energie = Math.min(Math.max(energie, 0), 100);
    }

    public int getEnergie() { return energie; }
    
    public void ajouterEnergie(int valeur) {
        this.energie = Math.min(energie + valeur, 100);
    }
    
    public void retirerEnergie(int valeur) {
        this.energie = Math.max(energie - valeur, 0);
    }
}