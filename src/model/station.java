package model;

import java.util.List;
import state.stateStation;

public class station {

    private String id;
    private stateStation state;
    private java.util.List<Emplacement> emplacements;

    public station() {
    }

    public station(List<Emplacement> emplacements) {
        this.emplacements = emplacements;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public stateStation getState() {
        return state;
    }

    public void setState(stateStation state) {
        this.state = state;
    }

    public List<Emplacement> getEmplacements() {
        return emplacements;
    }

    public void setEmplacements(List<Emplacement> emplacements) {
        this.emplacements = emplacements;
    }

    public List<Emplacement> getListDeposable() {
        return null;
    }

    public List<Emplacement> getListretirable() {
        return null;
    }

    public List<Emplacement> getListDistribuable() {
        return null;
    }

    public List<Emplacement> getListvolable() {
        return null;
    }

    public double getPourcentageOccupation() {
        return 0.0;
    }

    public void depotAleatoire() {
    }

    public void retraitAleatoire() {
    }

    public void volAleatoire() {
    }

    public void notifyEvent() {
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
