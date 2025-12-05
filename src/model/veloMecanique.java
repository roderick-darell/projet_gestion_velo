package model;

public class veloMecanique extends Velo {

    private int nbinterval;

    public veloMecanique() {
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
