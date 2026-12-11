package excepcions;

/**
 * Es llança quan no hi ha cap pacient amb el codi buscat.
 *
 * @author Nom1 Cognom1
 * @author Nom2 Cognom2
 */
public class PacientNoTrobatException extends Exception {

    /**
     * Crea l'excepció amb el seu missatge.
     *
     * @param codi codi que s'ha buscat
     */
    public PacientNoTrobatException(int codi) {
        super("No hi ha cap pacient amb el codi " + codi);
    }
}
