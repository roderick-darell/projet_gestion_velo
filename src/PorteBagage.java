public class PorteBagage extends VeloDecorator {

    public PorteBagage(Velo velo) {
        super(velo);
    }

    @Override
    public void setPrix(int prix) {
        veloDecore.setPrix(prix);
    }

    @Override
    public String toString() {
        return veloDecore.toString();
    }
}

