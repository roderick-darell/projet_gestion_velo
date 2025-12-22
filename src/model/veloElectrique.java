package MODEL;

import STATE.state;
import VISITOR.abstractVisitor;

public class veloElectrique extends Velo {

    

    public veloElectrique(state state ,double prixBase) {
        super(state,prixBase);
        compteurElec++;
        this.id = "VELEC" + compteurElec;


    }
  



 

    @Override
    public double getPrix() {
        return prix;
    }
    public String getId(){
        return this.id;
    }
      public String toString(){
        return "veloelectrique id:" +this.getId()+"etat:"+this.state.toString()+"prix:"+this.getPrix();
    }
   
}
