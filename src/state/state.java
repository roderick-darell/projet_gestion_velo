package state;
public abstract class state{

    protected int nbIntervallesConsecutifs;

    public state() {
        this.nbIntervallesConsecutifs = 0;
    }

    public int getNbIntervallesConsecutifs() {
        return nbIntervallesConsecutifs;
    }

    public void resetIntervalle() {
        this.nbIntervallesConsecutifs = 0;
    }

    public void incrementerIntervalle() {
        this.nbIntervallesConsecutifs++;
    }

    /** Libellé "métier" (ex: "Disponible", "En réparation") */
    protected abstract String libelle();

    @Override
    public String toString() {
        return libelle();
        
    }
}
