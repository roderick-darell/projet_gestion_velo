package model;

import state.state;

public class veloElectrique extends Velo {

    

    public veloElectrique(state state ,double prixBase) {
        super(state,prixBase);
        compteurElec++;
        this.id = "VELEC" + compteurElec;

    }



 

    @Override
    public double getPrix() {
        return prixBase;
    }
    public String getId(){
        return this.id;
    }
      public String toString(){
        return "veloelectrique id:" +this.getId()+"etat:"+this.state.toString()+"prix:"+this.getPrix()+"nb intervale de temps d'usage consecutif:";
    }
   
}
