package dades;

public class PacientAltres extends Pacient {

    private String descripcio;

    public PacientAltres(String nom, int edat, boolean alergia, String descripcio) {
        super(nom, edat, alergia);
        this.descripcio = descripcio;
    }

    /** @return descripció del pacient */
    public String getDescripcio() {
        return descripcio;
    }

    /** @return ALTRES */
    @Override
    public Especialitat getEspecialitat() {
        return Especialitat.ALTRES;
    }

    /** @return dades del pacient */
    @Override
    public String toString() {
        return super.toString() + " | descripció: " + descripcio;
    }
}