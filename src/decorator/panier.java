package decorator;

public class panier extends Decorator {

    public panier() {
    }

    public panier(element element, double prix) {
        super(element, prix);
    }

    @Override
    public String getId() {
        return element != null ? element.getId() : null;
    }
}
