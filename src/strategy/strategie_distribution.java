package STRATEGY;

import java.util.List;
import MODEL.plan;
import MODEL.station;

/*
 * Une strategie de distribution sert a dire comment on va
 * reequilibrer les stations entre elles.
 *
 * Elle prend l'etat actuel des stations et retourne un plan
 * qui explique quoi faire (deplacer des velos).
 *
 * IMPORTANT :
 *  - la strategie ne deplace rien elle meme
 *  - elle retourne juste un plan faisable
 */
public interface strategie_distribution {

    /*
     * A partir des stations connues, la strategie construit
     * un plan de redistribution.
     *
     * Le plan peut etre vide si rien n'est possible.
     */
    plan getPlanDistribution(List<station> stations);
}
