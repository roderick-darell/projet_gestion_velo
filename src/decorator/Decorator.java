package decorator;

public abstract class Decorator implements element {

    protected element element;
    protected double fact;
    protected String str;

    public Decorator() {
    }

    public Decorator(element element,double fact) {
        this.element = element;
        this.fact = fact;
        
    }

    public element getElement() {
        return element;
    }

    public void setElement(element element) {
        this.element = element;
    }

    public  abstract double getPrix();
    public abstract String toString();
        
    

   
}
