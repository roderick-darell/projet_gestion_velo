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
        return this.isOccuped;
    }

    public Velo getVelo()throws empltyEmplacementExeption {
        if (!this.isOccuped){
            throw new empltyEmplacementExeption("cet emplacement est vide");
        }
        return velo;
    }

    public void setVelo(Velo velo) throws empltyEmplacementExeption {
         if (this.isOccuped){
            throw new empltyEmplacementExeption("cet emplacement n'est vide");
        }
        this.velo = velo;
    }
    public void replaceVelo(Velo velo) throws noVeloExpetion{
         if (this.isOccuped){
            throw new noVeloExpetion("cet emplacement est cense etre occupe");
        }
        this.velo = velo;


    }
}
