package MODEL;

import STATE.state;
import VISITOR.abstractVisitor;

public class veloMecanique extends Velo {

  

    public veloMecanique(state state ,double prixBase) {
        super(state,prixBase);
        compteurMeca++;
        this.id = "VMECA" + compteurMeca;
      

    }
  



    @Override
    public double getPrix() {
        return prix;
    }
    public String toString(){
        return "velomecanique id:" +this.getId()+"etat:"+this.state.toString()+"prix:"+this.getPrix()+"nb intervale de temps d'usage consecutif:";
    }
}
