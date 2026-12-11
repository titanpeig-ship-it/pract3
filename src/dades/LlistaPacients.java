package dades;

import excepcions.PacientNoTrobatException;
import excepcions.SalaPlenaException;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Scanner;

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

    /**
     * Suma x punts al grau de tots els pacients de la llista.
     *
     * @param x punts a sumar
     */
    public void incrementarGrauTots(double x) {
        for (int i = 0; i < nElem; i++) {
            llista[i].incrementarGrau(x);
        }
    }

    /**
     * Treu de la llista el pacient més urgent (el de grau més alt). Ignora els
     * que encara no tenen grau. Si hi ha empat, surt el que porta més estona
     * esperant.
     *
     * @return el pacient tret, o null si no n'hi ha cap amb grau assignat
     */
    public Pacient treureMesUrgent() {
        int posicio = -1;
        for (int i = 0; i < nElem; i++) {
            if (llista[i].getGrau() != -1) {
                if (posicio == -1 || llista[i].getGrau() > llista[posicio].getGrau()) {
                    posicio = i;
                }
            }
        }
        if (posicio == -1) {
            return null;
        }
        Pacient p = llista[posicio];
        for (int i = posicio; i < nElem - 1; i++) {
            llista[i] = llista[i + 1];
        }
        nElem--;
        llista[nElem] = null;
        return p;
    }

    /**
     * Compta els pacients d'una especialitat.
     *
     * @param esp especialitat a comptar (CARDIOLOGIA, TRAUMATOLOGIA, GINECOLOGIA o
     *            ALTRES)
     * @return nombre de pacients d'aquesta especialitat
     */
    public int quantsEspecialitat(String esp) {
        int n = 0;
        for (int i = 0; i < nElem; i++) {
            if (llista[i].getEspecialitat().equals(esp)) {
                n++;
            }
        }
        return n;
    }

    /**
     * Busca el grau d'urgència més alt d'una especialitat.
     *
     * @param esp especialitat a consultar
     * @return el grau més alt, o -1 si no hi ha cap pacient amb grau en aquesta
     *         especialitat
     */
    public double grauMaxEspecialitat(String esp) {
        double max = -1;
        for (int i = 0; i < nElem; i++) {
            if (llista[i].getEspecialitat().equals(esp) && llista[i].getGrau() > max) {
                max = llista[i].getGrau();
            }
        }
        return max;
    }

    /**
     * Compta els pacients amb al·lèrgia.
     *
     * @return nombre de pacients amb al·lèrgia
     */
    public int quantsAlergia() {
        int n = 0;
        for (int i = 0; i < nElem; i++) {
            if (llista[i].getAlergia()) {
                n++;
            }
        }
        return n;
    }

    /**
     * Compta les dones amb diabetis gestacional.
     *
     * @return nombre de pacients de ginecologia amb diabetis gestacional
     */
    public int quantesDiabetis() {
        int n = 0;
        for (int i = 0; i < nElem; i++) {
            if (llista[i] instanceof PacientGinecologia) {
                PacientGinecologia g = (PacientGinecologia) llista[i];
                if (g.getDiabetis()) {
                    n++;
                }
            }
        }
        return n;
    }

    /**
     * Compta els pacients de cardiologia amb més de x minuts des de l'inici dels
     * símptomes.
     *
     * @param x minuts
     * @return nombre de pacients de cardiologia amb més de x minuts
     */
    public int quantsCardioMesMinuts(int x) {
        int n = 0;
        for (int i = 0; i < nElem; i++) {
            if (llista[i] instanceof PacientCardiologia) {
                PacientCardiologia c = (PacientCardiologia) llista[i];
                if (c.getMinuts() > x) {
                    n++;
                }
            }
        }
        return n;
    }

    /**
     * Retorna el nombre de pacients que hi ha a la sala.
     *
     * @return nombre de pacients
     */
    public int getNElem() {
        return nElem;
    }

    /**
     * Retorna el pacient d'una posició.
     *
     * @param i posició (de 0 a nElem-1)
     * @return el pacient d'aquesta posició
     */
    public Pacient getPacient(int i) {
        return llista[i];
    }

    /**
     * Carrega pacients d'un fitxer de text i els afegeix a la llista. Una línia per
     * pacient, separada per ";" i amb aquest format:
     * 
     * <pre>
     * CARDIOLOGIA;nom;edat;alergia;minuts
     * TRAUMATOLOGIA;nom;edat;alergia;zona
     * GINECOLOGIA;nom;edat;alergia;primerFill;diabetis
     * ALTRES;nom;edat;alergia;descripcio
     * </pre>
     *
     * @param fitxer nom del fitxer de text
     * @return nombre de pacients carregats
     * @throws FileNotFoundException    si el fitxer no existeix
     * @throws SalaPlenaException       si la sala s'omple abans d'acabar el fitxer
     * @throws IllegalArgumentException si alguna línia no té el format correcte
     */
    public int carregarDeText(String fitxer) throws FileNotFoundException, SalaPlenaException {
        Scanner sc = new Scanner(new File(fitxer));
        int quants = 0;
        try {
            while (sc.hasNextLine()) {
                String linia = sc.nextLine();
                if (!linia.trim().equals("")) {
                    afegir(crearDeLinia(linia));
                    quants++;
                }
            }
        } finally {
            sc.close();
        }
        return quants;
    }

    /**
     * Crea un pacient a partir d'una línia del fitxer de text.
     *
     * @param linia línia amb els camps separats per ";"
     * @return el pacient creat
     * @throws IllegalArgumentException si el tipus no existeix, falten camps o un
     *                                  número és incorrecte
     */
    private Pacient crearDeLinia(String linia) {
        String[] t = linia.split(";");
        String tipus = t[0].trim();
        int camps;
        if (tipus.equals("GINECOLOGIA")) {
            camps = 6;
        } else if (tipus.equals("CARDIOLOGIA") || tipus.equals("TRAUMATOLOGIA") || tipus.equals("ALTRES")) {
            camps = 5;
        } else {
            throw new IllegalArgumentException("Tipus desconegut a la línia: " + linia);
        }
        if (t.length < camps) {
            throw new IllegalArgumentException("Falten camps a la línia: " + linia);
        }
        String nom = t[1].trim();
        int edat = Integer.parseInt(t[2].trim());
        boolean alergia = Boolean.parseBoolean(t[3].trim());
        if (tipus.equals("GINECOLOGIA")) {
            return new PacientGinecologia(nom, edat, alergia,
                    Boolean.parseBoolean(t[4].trim()), Boolean.parseBoolean(t[5].trim()));
        } else if (tipus.equals("CARDIOLOGIA")) {
            return new PacientCardiologia(nom, edat, alergia, Integer.parseInt(t[4].trim()));
        } else if (tipus.equals("TRAUMATOLOGIA")) {
            return new PacientTraumatologia(nom, edat, alergia, t[4].trim());
        } else {
            return new PacientAltres(nom, edat, alergia, t[4].trim());
        }
    }

    /**
     * Afegeix les dades d'un pacient al final d'un fitxer de text (no el
     * sobreescriu).
     *
     * @param p      pacient que s'ha atès
     * @param fitxer nom del fitxer de text
     * @throws IOException si hi ha un error d'escriptura
     */
    public void guardarPacientText(Pacient p, String fitxer) throws IOException {
        FileWriter fw = new FileWriter(fitxer, true);
        try {
            fw.write(p.toString() + "\n");
        } finally {
            fw.close();
        }
    }

    /**
     * Guarda tota la llista de pacients en un fitxer serialitzat.
     *
     * @param fitxer nom del fitxer
     * @throws IOException si hi ha un error d'escriptura
     */
    public void guardarSerialitzat(String fitxer) throws IOException {
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fitxer));
        try {
            out.writeObject(this);
        } finally {
            out.close();
        }
    }

    /**
     * Carrega una llista de pacients d'un fitxer serialitzat i posa al dia el
     * comptador de codis perquè els nous pacients no repeteixin codi.
     *
     * @param fitxer nom del fitxer
     * @return la llista carregada
     * @throws IOException            si el fitxer no existeix o no es pot llegir
     * @throws ClassNotFoundException si el fitxer conté una classe desconeguda
     */
    public static LlistaPacients carregarSerialitzat(String fitxer)
            throws IOException, ClassNotFoundException {
        ObjectInputStream in = new ObjectInputStream(new FileInputStream(fitxer));
        LlistaPacients l;
        try {
            l = (LlistaPacients) in.readObject();
        } finally {
            in.close();
        }
        int max = 0;
        for (int i = 0; i < l.nElem; i++) {
            if (l.llista[i].getCodi() > max) {
                max = l.llista[i].getCodi();
            }
        }
        Pacient.setComptador(max);
        return l;
    }
}