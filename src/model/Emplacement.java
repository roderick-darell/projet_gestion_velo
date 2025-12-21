package model;

public class Emplacement {
    private final int index;
    private boolean isOccuped;
    private Velo velo;

    public Emplacement(int index ) {
        this.isOccuped=false;
        this.index = index;
    }
    public Emplacement(Velo velo,int index){
        this.isOccuped=true;
        this.velo=velo;
        this.index = index;
    }
       public int getIndex() {
        return index;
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
    public void liberer(){
        this.isOccuped=false;
        this.velo=null;
    }
}
