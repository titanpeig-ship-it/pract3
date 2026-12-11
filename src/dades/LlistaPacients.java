package dades;

import excepcions.PacientNoTrobatException;
import excepcions.SalaPlenaException;

/**
 * Llista de pacients de la sala d'espera d'urgències (taula + nElem, sense
 * ArrayList).
 *
 * @author Nom1 Cognom1
 * @author Nom2 Cognom2
 */
public class LlistaPacients implements Serializable {

    private static final int CAPACITAT = 30;

    private Pacient[] llista;
    private int nElem;

    /**
     * Crea una sala d'espera buida amb capacitat per a 30 pacients.
     */
    public LlistaPacients() {
        llista = new Pacient[CAPACITAT];
        nElem = 0;
    }

    /**
     * Afegeix un pacient al final de la llista.
     *
     * @param p pacient que arriba a la sala
     * @throws SalaPlenaException si la sala ja està plena
     */
    public void afegir(Pacient p) throws SalaPlenaException {
        if (nElem == CAPACITAT) {
            throw new SalaPlenaException();
        }
        llista[nElem] = p;
        nElem++;
    }

    /**
     * Assigna el grau d'urgència al pacient amb el codi indicat (cribratge).
     *
     * @param codi codi del pacient
     * @throws PacientNoTrobatException si no hi ha cap pacient amb aquest codi
     */
    public void assignarGrau(int codi) throws PacientNoTrobatException {
        int i = 0;
        boolean trobat = false;
        while (i < nElem && !trobat) {
            if (llista[i].getCodi() == codi) {
                trobat = true;
            } else {
                i++;
            }
        }
        if (!trobat) {
            throw new PacientNoTrobatException(codi);
        }
        llista[i].assignarGrau();
    }
}