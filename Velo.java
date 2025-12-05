package model;

import decorator.element;
import state.state;

public abstract class Velo implements element {

    protected static int compteurMeca = 0;
    protected static int compteurElec = 0;

    protected state state;
    protected String id;
    protected double prixBase;

    public Velo() {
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
        return prixBase;
    }

    public void setPrixBase(double prixBase) {
        this.prixBase = prixBase;
    }
     public void display(){
        System.out.println(this.getId());
        
    }
    

    

    public abstract void incremente_interval();
    public abstract void reset_interval();
}
