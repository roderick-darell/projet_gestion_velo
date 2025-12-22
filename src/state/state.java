package STATE;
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
    public <T extends state> void resetSousEtat(Class<? extends T> type)
        throws DoublonEtatException {

    T s = getSousEtat(type);   // utilise ton helper existant
    if (s != null) {
        s.resetIntervalle();
    }
}

     /**
     * Indique si cet état est (ou contient) un sous-état du type demandé.
     * Version NON récursive : suppose que le composite est aplati.
     */
    public boolean contient(Class<? extends state> type) throws DoublonEtatException {
        return getSousEtat(type) != null;
    }
    /**
     * Retourne l'unique sous-état du type demandé :
     * - si this est du type : retourne this casté
     * - si this est un Compositestate aplati : cherche dans sa liste
     * - absent : null
     * - doublon : DoublonEtatException
     *
     * Version NON récursive : suppose composite aplati.
     */
    public <T extends state> T getSousEtat(Class<? extends T> type) throws DoublonEtatException {
        if (type == null) return null;

        
        // Cas simple
        if (!(this instanceof Compositestate cs)) {
            return type.isInstance(this) ? type.cast(this) : null;
        }

        // Cas composite aplati
        T found = null;
        int count = 0;

        for (state child : cs.getstates()) {
            if (type.isInstance(child)) {
                count++;
                if (count == 1) found = type.cast(child);
                if (count > 1) break;
            }
        }

        if (count > 1) {
            throw new DoublonEtatException(
                "Doublon d'état : " + type.getSimpleName() + " apparaît " + count + " fois dans " + this
            );
        }

        return found;
    }


    /** Libellé "métier" (ex: "Disponible", "En réparation") */
    protected abstract String libelle();

    @Override
    public String toString() {
        return libelle();
        
    }
}
