package decorator;

public abstract class Decorator implements element {

    protected element element;
    protected double prix;

    public Decorator() {
    }

    public Decorator(element element, double prix) {
        this.element = element;
        this.prix = prix;
    }

    public element getElement() {
        return element;
    }

    public void setElement(element element) {
        this.element = element;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    @Override
    public abstract String getId();
}
