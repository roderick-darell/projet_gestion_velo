package model;

public class Emplacement {
    private boolean isOccuped;
    private Velo velo;

    public Emplacement() {
        this.isOccuped=false;
    }
    public Emplacement(Velo velo){
        this.isOccuped=true;
        this.velo=velo;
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
    public void replaceVelo(){

    }
}
