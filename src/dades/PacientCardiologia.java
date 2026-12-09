package dades;

public class PacientCardiologia extends Pacient {

    private int minuts;

    public PacientCardiologia(String nom, int edat, boolean alergia, int minuts) {
        super(nom, edat, alergia);
        this.minuts = minuts;
    }

    /**
     * Grau per edat més 0.1 per cada 5 minuts (ex: 22 minuts = 4 cops = +0.4).
     *
     * @return grau calculat
     */
    @Override
    public double calcularGrau() {
        return super.calcularGrau() + (minuts / 5) * 0.1;
    }

    /** @return minuts des de l'inici dels símptomes */
    public int getMinuts() {
        return minuts;
    }

    /** @return CARDIOLOGIA */
    @Override
    public Especialitat getEspecialitat() {
        return Especialitat.CARDIOLOGIA;
    }

    /** @return dades del pacient */
    @Override
    public String toString() {
        return super.toString() + " | minuts: " + minuts;
    }
}