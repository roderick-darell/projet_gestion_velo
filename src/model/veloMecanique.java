package model;

import state.state;

public class veloMecanique extends Velo {

  

    public veloMecanique(state state ,double prixBase) {
        super(state,prixBase);
        compteurMeca++;
        this.id = "VMECA" + compteurMeca;
      

    }



    @Override
    public double getPrix() {
        return prixBase;
    }
    public String toString(){
        return "velomecanique id:" +this.getId()+"etat:"+this.state.toString()+"prix:"+this.getPrix()+"nb intervale de temps d'usage consecutif:";
    }
}
