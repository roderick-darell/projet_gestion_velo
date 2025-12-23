package MODEL;

/*
 * Cette exception est declenchee quand une station
 * referencee dans le plan de distribution n'existe pas
 * dans le centre de controle.
 *
 * Exemple :
 * 
 * 
 * 
 * 
 *  - id station source incorrect
 *  - id station destination incorrect
 */
public class StationIntrouvableException extends Exception {

    public StationIntrouvableException(String message) {
        super(message);
    }
}

