package STATE;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class reglesCompatibilite {
    private final Map<Class<? extends state>, Set<Class<? extends state>>> incompatibles = new HashMap<>();

    /** Déclare que a et b sont incompatibles (symétrique). */
    public void rendreIncompatibles(Class<? extends state> a, Class<? extends state> b) {
        ajouterSensUnique(a, b);
        ajouterSensUnique(b, a);
    }

    private void ajouterSensUnique(Class<? extends state> a, Class<? extends state> b) {
        incompatibles.computeIfAbsent(a, k -> new HashSet<>()).add(b);
    }

    /** Retourne vrai si a et b peuvent coexister. */
    public boolean estCompatible(Class<? extends state> a, Class<? extends state> b) {
        Set<Class<? extends state>> set = incompatibles.get(a);
        return set == null || !set.contains(b);
    }

    /** Règles par défaut de ton projet (tu peux en ajouter/retirer quand tu veux). */
    public static reglesCompatibilite reglesParDefaut() {
        reglesCompatibilite r = new reglesCompatibilite();

        // ici j'empeche qu'un velo ne soit a la fois en panne et en reparation vole et disponiblee ,disponible et loue 
        r.rendreIncompatibles(hors_Service.class, enReparation.class);
        r.rendreIncompatibles(vole.class, disponible.class);
        r.rendreIncompatibles(disponible.class, loue.class);

        
       

        return r;
    }

}
