package model;

public class veloElectrique extends Velo {

    private int nbinterval;
    private int nbintervaldecharge;
    private int nbintervaldechargeinit;
    private int prixinterval;

    public veloElectrique() {
    }

    public int getNbinterval() {
        return nbinterval;
    }

    public void setNbinterval(int nbinterval) {
        this.nbinterval = nbinterval;
    }

    public int getNbintervaldecharge() {
        return nbintervaldecharge;
    }

    public void setNbintervaldecharge(int nbintervaldecharge) {
        this.nbintervaldecharge = nbintervaldecharge;
    }

    public int getNbintervaldechargeinit() {
        return nbintervaldechargeinit;
    }

    public void setNbintervaldechargeinit(int nbintervaldechargeinit) {
        this.nbintervaldechargeinit = nbintervaldechargeinit;
    }

    public int getPrixinterval() {
        return prixinterval;
    }

    public void setPrixinterval(int prixinterval) {
        this.prixinterval = prixinterval;
    }

    public int getnbintervaldecharge() {
        return nbintervaldecharge;
    }

    public int getnbintervaldechargeinit() {
        return nbintervaldechargeinit;
    }

    public void setnbintervaldecharge(int nbintervaldecharge) {
        this.nbintervaldecharge = nbintervaldecharge;
    }

    @Override
    public void incremente_interval() {
    }

    @Override
    public double getPrix() {
        return 0.0;
    }

    @Override
    public void setprix(double prix) {
    }

    @Override
    public int getNbInterval() {
        return nbinterval;
    }

    @Override
    public String stationCourante() {
        return null;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
