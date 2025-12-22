package MODEL;

/*
 * Cette exception est declenchee quand le plan de distribution
 * est incorrect ou incoherent.
 *
 * Exemple :
 *  - plan null
 *  - action avec nbVelos <= 0
 *  - action incomplete
 */
public class PlanInvalideException extends Exception {

    public PlanInvalideException(String message) {
        super(message);
    }
}
