package MODEL;

import java.util.ArrayList;
import java.util.List;

/*
 * Le plan de distribution represente une suite d'actions
 * a effectuer par la personne chargee de redistribuer les velos.
 *
 * Le plan est volontairement simple :
 *  - on dit de quelle station on prend
 *  - vers quelle station on depose
 *  - combien de velos on deplace
 *
 * Le visiteur (humain ou robot) lit juste le plan
 * et execute les actions une par une.
 */
public class plan {

    /*
     * Une action correspond a un transfert de velos
     * d'une station source vers une station destination.
     */
    public static class Action {
        public String idSource;
        public String idDestination;
        public int nbVelos;
        public String commentaire;

        public Action(String idSource, String idDestination, int nbVelos, String commentaire) {
            this.idSource = idSource;
            this.idDestination = idDestination;
            this.nbVelos = nbVelos;
            this.commentaire = commentaire;
        }

        @Override
        public String toString() {
            return "de " + idSource + " vers " + idDestination +
                   " : " + nbVelos + " velos (" + commentaire + ")";
        }
    }

    private List<Action> actions;

    public plan() {
        this.actions = new ArrayList<>();
    }

    /*
     * Ajoute une action simple au plan
     */
    public void addTransfert(String source, String dest, int nbVelos, String commentaire) {
        if (nbVelos <= 0) return;
        actions.add(new Action(source, dest, nbVelos, commentaire));
    }

    /*
     * Retourne toutes les actions du plan
     */
    public List<Action> getActions() {
        return actions;
    }

    /*
     * Indique si le plan est vide (rien a faire)
     */
    public boolean estVide() {
        return actions.isEmpty();
    }

    @Override
    public String toString() {
        if (actions.isEmpty()) return "Plan vide (aucune redistribution)";
        String s = "Plan de distribution :\n";
        for (int i = 0; i < actions.size(); i++) {
            s += (i + 1) + ") " + actions.get(i) + "\n";
        }
        return s;
    }
}
