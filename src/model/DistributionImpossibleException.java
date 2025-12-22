package MODEL;

/*
 * Cette exception est declenchee quand une distribution
 * ne peut pas etre executee.
 *
 * Exemple :
 *  - pas assez de velos dans la station source
 *  - pas assez de places libres dans la station destination
 */
public class DistributionImpossibleException extends Exception {

    public DistributionImpossibleException(String message) {
        super(message);
    }
}

