package model;

public class veloElectrique extends Velo {

    private int nbinterval;
    private int nbintervaldecharge;
    private int nbintervaldechargeinit;

    public veloElectrique() {
        compteurElec++;
        this.id = "VELEC" + compteurElec;
        this.prixBase = 25;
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

    @Override
    public void incremente_interval() {
        this.nbinterval+=1;
    }
    @Override
    public void reset_interval(){
        this.nbinterval=0;
    }

    @Override
    public double getPrix() {
        return prixBase+25;
    }
    public String getId(){
        return this.id;
    }
   
}
