import java.util.List;
import java.util.ArrayList;


public class Station implements Observe {

    protected List<? extends Velo> listeVelo;
    private int capacite;
    private int nbIntervalleVide;
    private int nbIntervallePlein;
    private String id;

    public Station() {
    }

    public Station(List<? extends Velo> listeVelo) {
        this.listeVelo = listeVelo;
    }

    @Override
    public void notifier(Evenement evenement) {
    }

    public String getId() {
        return id;
    }

    public int getNbIntervalleVide() {
        return nbIntervalleVide;
    }

    public int getNbIntervallePlein() {
        return nbIntervallePlein;
    }

    public int getCapacite() {
        return capacite;
    }

    public List<Velo> getListeVeloDisponible() {
        return new ArrayList<Velo>();
    }

    public int getNbVeloDisponible() {
        return 0;
    }

    public int getPourcentageVeloCharge() {
        return 0;
    }

    public void depotRetraitAleatoire(List<User> users) {
    }

    public void checkVeloSimulation() {
    }

    public void checkStationSimulation() {
    }

    public void ajouterVelo(Velo velo) {
    }

    public void retirerVelo(Velo velo) {
    }

    public void deposerVelo(Velo velo) {
    }
}

