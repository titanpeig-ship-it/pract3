package dades;

import java.io.Serializable;

/**
 * Classe abstracta que representa un pacient que arriba a urgències.
 * Conté les dades comunes a tots els pacients i el càlcul base del grau
 * d'urgència (edat / 20), que cada subclasse amplia segons l'especialitat.
 *
 * @author Nom1 Cognom1
 * @author Nom2 Cognom2
 * @version 1.0
 */
public abstract class Pacient implements Serializable {

    /** Versió per a la serialització. */
    private static final long serialVersionUID = 1L;

    /** Valor del grau quan encara no s'ha fet el cribratge. */
    public static final double SENSE_GRAU = -1;

    /** Grau d'urgència màxim permès. */
    public static final double GRAU_MAXIM = 5;

    /** Comptador compartit per generar codis únics (1, 2, 3...). */
    private static int comptador = 0;

    /** Codi identificador únic del pacient. */
    private final int codi;
    /** Nom i cognoms del pacient. */
    private String nom;
    /** Edat en anys. */
    private int edat;
    /** Indica si té al·lèrgia a algun medicament. */
    private boolean alergia;
    /** Grau d'urgència (0..5), o SENSE_GRAU si encara no s'ha assignat. */
    private double grauUrgencia;

    /**
     * Crea un pacient nou amb un codi automàtic i sense grau assignat.
     *
     * @param nom     nom i cognoms del pacient
     * @param edat    edat en anys
     * @param alergia true si té al·lèrgia a algun medicament
     */
    public Pacient(String nom, int edat, boolean alergia) {
        comptador++;
        this.codi = comptador;
        this.nom = nom;
        this.edat = edat;
        this.alergia = alergia;
        this.grauUrgencia = SENSE_GRAU;
    }

    /**
     * Constructor de còpia: crea un pacient amb les mateixes dades
     * (i el mateix codi) que un altre. L'utilitzen els mètodes copia().
     *
     * @param altre pacient que es vol copiar
     */
    protected Pacient(Pacient altre) {
        this.codi = altre.codi;
        this.nom = altre.nom;
        this.edat = altre.edat;
        this.alergia = altre.alergia;
        this.grauUrgencia = altre.grauUrgencia;
    }

    /**
     * Calcula el grau d'urgència base a partir de l'edat (edat / 20).
     * Les subclasses el sobreescriuen per sumar-hi els punts extra.
     *
     * @return grau d'urgència calculat, sense limitar
     */
    public double calcularGrau() {
        return edat / 20.0;
    }

    /**
     * Assigna el grau d'urgència al pacient (moment del cribratge),
     * limitat al màxim de 5.
     */
    public void assignarGrau() {
        grauUrgencia = Math.min(calcularGrau(), GRAU_MAXIM);
    }

    /**
     * Suma x punts al grau d'urgència, sense passar de 5.
     * Si el pacient encara no té grau assignat, no fa res.
     *
     * @param x punts que se sumen al grau
     */
    public void incrementarGrau(double x) {
        if (teGrauAssignat()) {
            grauUrgencia = Math.min(grauUrgencia + x, GRAU_MAXIM);
        }
    }

    /**
     * Indica si el pacient ja ha passat pel cribratge.
     *
     * @return true si té grau assignat
     */
    public boolean teGrauAssignat() {
        return grauUrgencia != SENSE_GRAU;
    }

    /**
     * Retorna l'especialitat a la qual s'ha derivat el pacient.
     *
     * @return especialitat del pacient
     */
    public abstract Especialitat getEspecialitat();

    /**
     * Crea una còpia del pacient (del mateix tipus i amb les mateixes dades).
     *
     * @return nou objecte igual a aquest
     */
    public abstract Pacient copia();

    /**
     * Actualitza el comptador de codis perquè el següent pacient creat
     * tingui un codi més gran que tots els existents. S'utilitza després
     * de carregar un fitxer serialitzat, ja que els atributs static no es guarden.
     *
     * @param codiMesGran codi més gran que hi ha a la llista
     */
    public static void actualitzarComptador(int codiMesGran) {
        if (codiMesGran > comptador) {
            comptador = codiMesGran;
        }
    }

    /**
     * Retorna el codi del pacient.
     *
     * @return codi identificador
     */
    public int getCodi() {
        return codi;
    }

    /**
     * Retorna el nom del pacient.
     *
     * @return nom i cognoms
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retorna l'edat del pacient.
     *
     * @return edat en anys
     */
    public int getEdat() {
        return edat;
    }

    /**
     * Indica si el pacient té al·lèrgia a algun medicament.
     *
     * @return true si té al·lèrgia
     */
    public boolean teAlergia() {
        return alergia;
    }

    /**
     * Retorna el grau d'urgència actual.
     *
     * @return grau (0..5), o SENSE_GRAU si no s'ha assignat
     */
    public double getGrauUrgencia() {
        return grauUrgencia;
    }

    /**
     * Retorna les dades comunes del pacient en forma de text.
     *
     * @return text amb codi, especialitat, nom, edat, al·lèrgia i grau
     */
    @Override
    public String toString() {
        String grau;
        if (teGrauAssignat()) {
            grau = String.format("%.2f", grauUrgencia);
        } else {
            grau = "pendent";
        }
        return "[" + codi + "] " + getEspecialitat() + " - " + nom + ", " + edat
                + " anys, al·lèrgia: " + (alergia ? "sí" : "no") + ", grau: " + grau;
    }
}