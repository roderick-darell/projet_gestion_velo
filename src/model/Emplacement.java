package model;

public class Emplacement {

    private Velo velo;

    public Emplacement() {
    }

    public boolean estOccupe() {
        return velo != null;
    }

    public Velo getVelo() {
        return velo;
    }

    public void setVelo(Velo velo) {
        this.velo = velo;
    }
}
