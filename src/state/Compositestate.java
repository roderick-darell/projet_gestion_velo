package STATE;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
public class Compositestate extends state {
    private final List<state> states;
    private final reglesCompatibilite regles;

    /** Constructeur vide     : utilise les règles par défaut. */
    public Compositestate() {
        this(reglesCompatibilite.reglesParDefaut());
    }

    /** Constructeur    vide avec règles pe  rsonnalisées (évolutif/testable). */
    public Compositestate(reglesCompatibilite regles) {
        this.states = new ArrayList<>();
        this.regles = Objects.requireNonNull(regles, "regles ne peut pas être null");
    }

    /** Constructeur avec list  e initiale + règles par défaut. */
    public Compositestate(ArrayList<state> initial) throws DoublonEtatException,EtatIncompatibleException {
        this(initial, reglesCompatibilite.reglesParDefaut());
    }
    @Override
public void resetIntervalle() {
    for (state s : states) {
        if (s != null) s.resetIntervalle();
    }
    this.nbIntervallesConsecutifs = 0;
}

@Override
public void incrementerIntervalle() {
    for (state s : states) {
        if (s != null) s.incrementerIntervalle();
    }
    this.nbIntervallesConsecutifs++;
}


    /** Constructeur avec   liste initia  le + règles personnalisées. */
    public Compositestate(ArrayList<state> initial, reglesCompatibilite regles) throws DoublonEtatException,EtatIncompatibleException{
        this(regles);
        if (initial != null) {
            for (state e : initial) {
                if (e != null) ajouter(e);
            }
        }
    }

    /** Ajoute un état en e  pêchant doublons + incompatibilités. */
    public void ajouter(state state)  throws DoublonEtatException,EtatIncompatibleException{
        Objects.requireNonNull(state, "state ne peut pas être null");

        // applati si on ajoute un composite : applique les règles aux enfants
        if (state instanceof Compositestate ce) {
            for (state enfant : ce.getstates()) {
                ajouter(enfant);
            }
            return;
        }

        // 1) Doublon : même classe déjà présente
        if (contientClasse(state.getClass())) {
            throw new DoublonEtatException(
                "Doublon interdit : l'état \"" + state + "\" est déjà présent dans [" + this + "]."
            );
        }

        // 2) Compatibilité : on compare avec tous les états déjà présents
        for (state existant : states) {
            if (!regles.estCompatible(existant.getClass(), state.getClass())) {
                throw new EtatIncompatibleException(
                    "États incompatibles : \"" + existant + "\" ne peut pas coexister avec \"" + state + "\"."
                );
            }
        }

        states.add(state);
    }

    private boolean contientClasse(Class<? extends state> clazz) {
        for (state e : states) {
            if (e.getClass().equals(clazz)) return true;
        }
        return false;
    }

    public List<state> getstates() {
        return Collections.unmodifiableList(states);
    }

    @Override
    protected String libelle() {
        return "Composite";
    }

    @Override
    public String toString() {
        if (states.isEmpty()) return "Aucun état";

        StringJoiner joiner = new StringJoiner(" + ");
        for (state e : states) {
            joiner.add(e.toString());
        }
        return joiner.toString();
    }

}
