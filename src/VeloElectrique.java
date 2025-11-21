public class VeloElectrique extends VeloAbstrait {

    private int nbIntervallesAvantDecharge;

    public VeloElectrique() {
        super();
    }

    public VeloElectrique(String id, int prixIntervalleTemps, int nbIntervallesAvantDecharge) {
        super(id, prixIntervalleTemps);
        this.nbIntervallesAvantDecharge = nbIntervallesAvantDecharge;
    }

    public int getNbIntervallesAvantDecharge() {
        return nbIntervallesAvantDecharge;
    }

    public void setNbIntervallesAvantDecharge(int nbIntervallesAvantDecharge) {
        this.nbIntervallesAvantDecharge = nbIntervallesAvantDecharge;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

