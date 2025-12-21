package state;

import java.util.ArrayList;
import java.util.List;

public final class StateUtils {

    private StateUtils() {}

    /**
     * Vrai si l'état s (ou un sous-état dans un Compositestate) est instance de type.
     * - Si doublon -> DoublonEtatException
     */
    public static boolean contientSousEtat(state s, Class<? extends state> type)
            throws DoublonEtatException {
        return getSousEtatNonGenerique(s, type) != null;
    }

    /**
     * Retourne le sous-état typé (T) si présent une seule fois.
     * - absent -> null
     * - doublon -> DoublonEtatException
     */
    public static <T extends state> T getSousEtat(state s, Class<T> type)
            throws DoublonEtatException {

        if (s == null || type == null) return null;

        List<T> trouves = new ArrayList<>();
        collectSousEtats(s, type, trouves);

        if (trouves.isEmpty()) return null;

        if (trouves.size() > 1) {
            throw new DoublonEtatException(
                "Doublon d'état : " + type.getSimpleName()
                + " apparaît " + trouves.size() + " fois dans " + s
            );
        }

        return trouves.get(0);
    }

    // ----------------------------------------------------------------
    // Interne : version non générique (pour contientSousEtat)
    // ----------------------------------------------------------------
    private static state getSousEtatNonGenerique(state s, Class<? extends state> type)
            throws DoublonEtatException {

        if (s == null || type == null) return null;

        int count = 0;
        state found = null;

        // on collecte en parcourant récursivement
        List<state> tout = new ArrayList<>();
        collectTousSousEtats(s, tout);

        for (state e : tout) {
            if (type.isInstance(e)) {
                count++;
                found = e;
                if (count > 1) break;
            }
        }

        if (count > 1) {
            throw new DoublonEtatException(
                "Doublon d'état : " + type.getSimpleName()
                + " apparaît " + count + " fois dans " + s
            );
        }

        return found;
    }

    private static void collectTousSousEtats(state s, List<state> out) {
        if (s == null) return;

        out.add(s);

        if (s instanceof Compositestate cs) {
            for (state child : cs.getstates()) {
                collectTousSousEtats(child, out);
            }
        }
    }

    // ----------------------------------------------------------------
    // Interne : collecte typée (pour getSousEtat)
    // ----------------------------------------------------------------
    private static <T extends state> void collectSousEtats(state s, Class<T> type, List<T> trouves) {
        if (s == null) return;

        if (type.isInstance(s)) {
            trouves.add(type.cast(s));
        }

        if (s instanceof Compositestate cs) {
            for (state child : cs.getstates()) {
                collectSousEtats(child, type, trouves);
            }
        }
    }
}
