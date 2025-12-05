package decorator;

public class porteBagage extends Decorator {

    public porteBagage() {
    }

    public porteBagage(element element, double prix) {
        super(element, prix);
    }

    @Override
    public String getId() {
        return element != null ? element.getId() : null;
    }
}
