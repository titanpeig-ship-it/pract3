package dades;

public class PacientGinecologia extends Pacient {

    private boolean primerFill;
    private boolean diabetis;

    public PacientGinecologia(String nom, int edat, boolean alergia, boolean primerFill, boolean diabetis) {
        super(nom, edat, alergia);
        this.primerFill = primerFill;
        this.diabetis = diabetis;
    }

    /**
     * Grau per edat més els punts de ginecologia.
     *
     * @return grau calculat
     */
    @Override
    public double calcularGrau() {
        double g = super.calcularGrau();
        if (primerFill) {
            g = g + 0.3;
        }
        if (diabetis) {
            g = g + 0.5;
        }
        return g;
    }

    /** @return true si és el primer fill */
    public boolean getPrimerFill() {
        return primerFill;
    }

    /** @return true si té diabetis gestacional */
    public boolean getDiabetis() {
        return diabetis;
    }

    /** @return GINECOLOGIA */
    @Override
    public Especialitat getEspecialitat() {
        return Especialitat.GINECOLOGIA;
    }

    /** @return dades de la pacient */
    @Override
    public String toString() {
        return super.toString() + " | primer fill: " + primerFill + ", diabetis: " + diabetis;
    }
}