package model;

import decorator.element;
import state.state;

public abstract class Velo implements element {

    protected state state;
    protected int nbinterval;
    protected String id;
    protected int prixInterval;
    protected int nblocationaffille;

    public Velo() {
    }

    public state getState() {
        return state;
    }

    public void setState(state state) {
        this.state = state;
    }

    public int getNbinterval() {
        return nbinterval;
    }

    public void setNbinterval(int nbinterval) {
        this.nbinterval = nbinterval;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getPrixInterval() {
        return prixInterval;
    }

    public void setPrixInterval(int prixInterval) {
        this.prixInterval = prixInterval;
    }

    public int getNblocationaffille() {
        return nblocationaffille;
    }

    public void setNblocationaffille(int nblocationaffille) {
        this.nblocationaffille = nblocationaffille;
    }

    public abstract void incremente_interval();

    public abstract double getPrix();

    public abstract void setprix(double prix);

    public abstract int getNbInterval();

    public abstract String stationCourante();

    @Override
    public String toString() {
        return super.toString();
    }
}
