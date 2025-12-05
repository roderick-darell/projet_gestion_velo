package model;

public class veloMecanique extends Velo {

    private int nbinterval;

    public veloMecanique() {
        compteurMeca++;
        this.id = "VMECA" + compteurMeca;
        this.prixBase = 20;
    }

    public int getNbinterval() {
        return nbinterval;
    }

    public void setNbinterval(int nbinterval) {
        this.nbinterval = nbinterval;
    }

    @Override
    public void incremente_interval() {
    }

    @Override
    public double getPrix() {
        return prixBase;
    }
}
