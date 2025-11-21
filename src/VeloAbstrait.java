public abstract class VeloAbstrait implements Velo {

    protected String id;
    protected int prixIntervalleTemps;
    protected Etat etatCourant;
    protected int nbIntervallesEnUsage;
    protected int nbLocationSucc;

    public VeloAbstrait() {
    }

    public VeloAbstrait(String id, int prixIntervalleTemps) {
        this.id = id;
        this.prixIntervalleTemps = prixIntervalleTemps;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getPrixIntervalleTemps() {
        return prixIntervalleTemps;
    }

    public void setPrixIntervalleTemps(int prixIntervalleTemps) {
        this.prixIntervalleTemps = prixIntervalleTemps;
    }

    public Etat getEtatCourant() {
        return etatCourant;
    }

    public void setEtatCourant(Etat etatCourant) {
        this.etatCourant = etatCourant;
    }

    public int getNbIntervallesEnUsage() {
        return nbIntervallesEnUsage;
    }

    public void setNbIntervallesEnUsage(int nbIntervallesEnUsage) {
        this.nbIntervallesEnUsage = nbIntervallesEnUsage;
    }

    public int getNbLocationSucc() {
        return nbLocationSucc;
    }

    public void setNbLocationSucc(int nbLocationSucc) {
        this.nbLocationSucc = nbLocationSucc;
    }

    @Override
    public int getPrix() {
        return prixIntervalleTemps;
    }

    @Override
    public void setPrix(int prix) {
        this.prixIntervalleTemps = prix;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

