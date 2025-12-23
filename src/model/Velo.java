package MODEL;

import DECORATOR.element;
import STATE.DoublonEtatException;
import STATE.state;
import VISITOR.abstractVisitor;


public abstract class Velo implements element  {

    protected static int compteurMeca = 0;
    protected static int compteurElec = 0;

    protected state state;
    protected String id;
    protected double prix;

    public Velo(state state ,double prixBase)  {
        this.state=state;
        this.prix=prixBase;
    }

    public state getState() {
        return state;
    }

    public void setState(state state) {
        this.state = state;
    }

    public String getId() {
        return id;
    }

    protected void setId(String id) {
        this.id = id;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrixBase(double prixBase) {
        this.prix = prixBase;
    }
     public void display(){
        System.out.println(this.getId());
        
    }
      public void accept(abstractVisitor av) throws DoublonEtatException {
        if(av==null) throw new IllegalArgumentException();
        av.visit(this); 

        }
    @Override
public String toString() {
    String type = this.getClass().getSimpleName();

    String nomEtat = "null";
    int duree = -1;
    try {
        if (state != null) {
            nomEtat = state.getClass().getSimpleName();
            duree = state.getNbIntervallesConsecutifs();
        }
    } catch (Exception e) {
        nomEtat = "etatErreur";
    }

    return type
        + " id=" + id
        + " etat=" + nomEtat
        + " dureeEtat=" + duree
        + " prix=" + String.format("%.2f", getPrix());
}
}
