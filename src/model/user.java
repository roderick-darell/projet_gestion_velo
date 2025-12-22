package MODEL;

import java.util.List;

import STATE.disponible;
import STATE.loue;
import STATE.state;
import STATE.vole;
import STATE.DoublonEtatException;


public class user {

    private double argent;          // montant possédé
    private Velo veloPossede;       // vélo actuellement possédé (loué ou volé)

    public user(double argentInitial) {
        this.argent = argentInitial;
        this.veloPossede = null;
    }

    public double getArgent() {
        return argent;
    }

    public Velo getVeloPossede() {
        return veloPossede;
    }

    /**
     * Louer un vélo à partir d'un emplacement d'une station.
     *
     * @param indexEmplacement index de l'emplacement
     * @param nbIntervallesSouhaites nombre d'intervalles de location souhaités
     * @param station station
     */
    public void rent(int indexEmplacement, int nbIntervallesSouhaites, station station)
            throws EmplacementInexistantException, EmplacementNonLouableException,
                   NotEnoughMoneyException, empltyEmplacementExeption ,DoublonEtatException{

        if (veloPossede != null) {
            throw new EmplacementNonLouableException("Utilisateur possède déjà un vélo.");
        }
        if (nbIntervallesSouhaites <= 0) {
            throw new IllegalArgumentException("nbIntervallesSouhaites doit être > 0");
        }

        // 1) Vérifier que l'index est louable (dans la liste retirable/louable)
        List<Integer> louables = station.getListretirable();
        if (!louables.contains(indexEmplacement)) {
            throw new EmplacementNonLouableException("Emplacement non louable: " + indexEmplacement);
        }

        // 2) Récupérer l'emplacement et le vélo
        Emplacement e = station.getEmplacementByIndex(indexEmplacement);
        Velo v = e.getVelo(); // peut lever empltyEmplacementExeption

        // 3) Vérifier argent
        double cout = v.getPrix() * nbIntervallesSouhaites;
        if (argent < cout) {
            throw new NotEnoughMoneyException(
                "Argent insuffisant. Possédé=" + argent + ", coût=" + cout
            );
        }

        // 4) Retirer le vélo de la station => emplacement devient vide
        e.liberer();
        station.notifierRetrait(indexEmplacement);

        // 5) Changer état du vélo -> loué et reset intervalle
        state nouvelEtat = new loue(nbIntervallesSouhaites);
        nouvelEtat.resetIntervalle();
        v.setState(nouvelEtat);


        // 7) Débiter argent et assigner vélo à l'utilisateur
        argent -= cout;
        veloPossede = v;
    }

    /**
     * Déposer le vélo possédé dans une station à un emplacement donné.
     *
     * @param indexEmplacement index où déposer
     * @param station station
     */
    public void deposit(int indexEmplacement, station station)
            throws EmplacementInexistantException, EmplacementNonDeposableException, eplacementAlreadyOccupied ,empltyEmplacementExeption{

        if (veloPossede == null) {
            throw new EmplacementNonDeposableException("Utilisateur ne possède aucun vélo à déposer.");
        }

        // 1) Vérifier que l'index est déposable (emplacement vide)
        List<Integer> deposables = station.getListDeposable();
        if (!deposables.contains(indexEmplacement)) {
            throw new EmplacementNonDeposableException("Emplacement non déposable: " + indexEmplacement);
        }

        // 2) Déposer
        Emplacement e = station.getEmplacementByIndex(indexEmplacement);
        e.setVelo(veloPossede);
        station.notifierDepot(indexEmplacement);

        // 3) État -> disponible + reset intervalle
        state nouvelEtat = new disponible();
        nouvelEtat.resetIntervalle();
        veloPossede.setState(nouvelEtat);

        

        // 5) L'utilisateur n'a plus de vélo
        veloPossede = null;
    }

    /**
     * Voler un vélo depuis une station (si l'emplacement est volable).
     *
     * @param indexEmplacement index de l'emplacement
     * @param station station
     */
    public void vole(int indexEmplacement, station station)
            throws EmplacementInexistantException, EmplacementNonVolableException, empltyEmplacementExeption ,DoublonEtatException{

    

        // 1) Vérifier volable via la station
        List<Integer> volables = station.getListvolable();
        if (!volables.contains(indexEmplacement)) {
            throw new EmplacementNonVolableException("Emplacement non volable: " + indexEmplacement);
        }

        // 2) Récupérer le vélo
        Emplacement e = station.getEmplacementByIndex(indexEmplacement);
        Velo v = e.getVelo();

        // 3) L'emplacement devient vide
        e.liberer();
        station.notifierVol(indexEmplacement);

        // 4) État -> volé + reset intervalle
        state nouvelEtat = new vole();
        nouvelEtat.resetIntervalle();
        v.setState(nouvelEtat);

        // 5) pas de location
        

       
    }

    /** Ajoute de l'argent (utile tests / recharge) */
    public void crediter(double montant) {
        if (montant < 0) throw new IllegalArgumentException("montant doit être >= 0");
        argent += montant;
    }
    public boolean aUnVelo() {
    return veloPossede != null;
}

}

