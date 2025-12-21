package decorator;

public class panier extends Decorator {

   

    public panier(element element, double fact) {
        super(element, fact);
        this.str="panier";
    }

    @Override
    public String toString() {
        return this.element.toString()+"accesoire:"+this.str;
    }
    public double  getPrix(){
        return this.getElement().getPrix()*1.10;
    }
}
