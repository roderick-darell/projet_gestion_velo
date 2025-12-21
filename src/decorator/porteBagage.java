package decorator;

public class porteBagage extends Decorator {
   

    public porteBagage() {
        this.str="porte bagage";
    }

    public porteBagage(element element, double fact) {
        super(element, fact);
        this.str="porte bagage";
    }
     @Override
    public String toString() {
        return this.element.toString()+"accesoire:"+this.str;
    }
    public double  getPrix(){
        return this.getElement().getPrix()*1.15;
    }

}
