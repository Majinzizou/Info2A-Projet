public abstract class Personnage {
    protected int energie;
    protected int inertie;
    protected int posX;
    protected int posY;

    public Personnage(int energie, int inertie, int posX, int posY) {
        this.energie = Math.min(energie, 100);
        this.inertie = inertie;
        this.posX = posX;
        this.posY = posY;
    }

    // Getters et setters
    public int getEnergie() { return energie; }
    public void setEnergie(int energie) { this.energie = Math.min(energie, 100); }
    
    public int getInertie() { return inertie; }
    public void setInertie(int inertie) { this.inertie = inertie; }
    
    public int getPosX() { return posX; }
    public int getPosY() { return posY; }
    public void setPosition(int x, int y) { this.posX = x; this.posY = y; }

    public int getForce() {
        return energie * inertie;
    }

    public abstract void deplacer(Plateau plateau, String direction);
    public abstract String toString();
}