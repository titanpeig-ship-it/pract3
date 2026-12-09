package dades;

public class PacientTraumatologia extends Pacient {

    private String zona;

    public PacientTraumatologia(String nom, int edat, boolean alergia, String zona) {
        super(nom, edat, alergia);
        this.zona = zona;
    }

    /** @return zona de la lesió */
    public String getZona() {
        return zona;
    }

    /** @return TRAUMATOLOGIA */
    @Override
    public Especialitat getEspecialitat() {
        return Especialitat.TRAUMATOLOGIA;
    }

    /** @return dades del pacient */
    @Override
    public String toString() {
        return super.toString() + " | zona: " + zona;
    }
}