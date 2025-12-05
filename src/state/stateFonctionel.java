package state;

import model.Velo;

public class stateFonctionel implements state {

    private int nbIntervalState;
    private int value;
    private Velo velo;

    public stateFonctionel() {
    }

    public stateFonctionel(Velo velo, int value) {
        this.velo = velo;
        this.value = value;
    }

    public int getNbIntervalState() {
        return nbIntervalState;
    }

    public void setNbIntervalState(int nbIntervalState) {
        this.nbIntervalState = nbIntervalState;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public Velo getVelo() {
        return velo;
    }

    public void setVelo(Velo velo) {
        this.velo = velo;
    }

    @Override
    public void incremente() {
    }

    @Override
    public void misZero() {
    }

    public int getInterval() {
        return nbIntervalState;
    }

    public String getId() {
        return velo != null ? velo.getId() : null;
    }

    public String getName() {
        return "stateFonctionel";
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
