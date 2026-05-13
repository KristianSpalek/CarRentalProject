import java.io.Serializable;

/**
 * Trieda {@code Ebike} reprezentuje elektrický bicykel v požičovni.
 * 
 * Je podtriedou {@link Bicykel}, implementuje rozhranie {@link Elektricke} a {@link Serializable}.
 */
public class Ebike extends Bicykel implements Elektricke, Serializable {

    private static final long serialVersionUID = 1L;

    /** Maximálna kapacita batérie v percentách */
    private static final int maximalnaKapacitaBaterie = 100;

    /** Aktuálna kapacita batérie v percentách */
    private int aktualnaKapacitaBaterie;

    /**
     * Konštruktor pre vytvorenie objektu Ebike.
     *
     * @param id ID bicykla
     * @param znacka Značka bicykla
     * @param model Model bicykla
     * @param rokVyroby Rok výroby
     * @param cena Cena prenájmu
     * @param dostupnost Dostupnosť bicykla (true = voľný, false = obsadený)
     * @param typBicykla Typ bicykla
     * @param aktualnaKapacitaBaterie Aktuálna kapacita batérie v percentách
     */
    public Ebike(int id, String znacka, String model, int rokVyroby, int cena, boolean dostupnost,
                 TypBicykla typBicykla, int aktualnaKapacitaBaterie) {
        super(id, znacka, model, rokVyroby, cena, dostupnost, typBicykla);
        setAktualnaKapacitaBaterie(aktualnaKapacitaBaterie);
    }

    /**
     * Vráti maximálnu kapacitu batérie.
     *
     * @return maximálna kapacita batérie v percentách
     */
    public static int getMaximalnaKapacitaBaterie() {
        return maximalnaKapacitaBaterie;
    }

    /**
     * Vráti aktuálnu kapacitu batérie.
     *
     * @return aktuálna kapacita batérie v percentách
     */
    public int getAktualnaKapacitaBaterie() {
        return this.aktualnaKapacitaBaterie;
    }

    /**
     * Nastaví aktuálnu kapacitu batérie.
     * Hodnota sa automaticky obmedzí medzi 0 a maximálnu kapacitu.
     *
     * @param aktualnaKapacitaBaterie nová hodnota kapacity batérie v percentách
     */
    public void setAktualnaKapacitaBaterie(int aktualnaKapacitaBaterie) {
        if (aktualnaKapacitaBaterie < 0) {
            this.aktualnaKapacitaBaterie = 0;
        } else if (aktualnaKapacitaBaterie > maximalnaKapacitaBaterie) {
            this.aktualnaKapacitaBaterie = maximalnaKapacitaBaterie;
        } else {
            this.aktualnaKapacitaBaterie = aktualnaKapacitaBaterie;
        }
    }

    /**
     * Nabije batériu na 100 %.
     * 
     * Vypíše pred a po nabití stav batérie.
     */
    @Override
    public void nabiBaterku() {
        System.out.println("Bateria je momentálne nabitá na: " + this.aktualnaKapacitaBaterie + " %");
        setAktualnaKapacitaBaterie(maximalnaKapacitaBaterie);
        System.out.println("Bateria bola nabitá na maximálnu kapacitu.");
    }
}
