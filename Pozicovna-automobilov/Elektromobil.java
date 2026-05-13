import java.io.Serializable;

/**
 * Trieda {@code Elektromobil} reprezentuje elektrické osobné vozidlo v požičovni.
 * <p>
 * Dedi z triedy {@link Automobil} a implementuje rozhranie {@link Elektricke},
 * ktoré zabezpečuje podporu nabíjania batérie.
 * </p>
 *
 * <p>
 * Trieda je {@link Serializable}, takže môže byť uložená do súboru spolu
 * s ostatnými vozidlami v garáži.
 * </p>
 */
public class Elektromobil extends Automobil implements Elektricke, Serializable {

    /** Serializačné ID triedy */
    private static final long serialVersionUID = 1L;

    /** Maximálna kapacita batérie v percentách */
    private static final int MAX_KAPACITA_BATERIE = 100;

    /** Aktuálna kapacita batérie v percentách */
    private int aktualnaKapacitaBaterie;

    /**
     * Konštruktor pre vytvorenie elektrického vozidla.
     *
     * @param id ID vozidla
     * @param znacka značka vozidla
     * @param model model vozidla
     * @param rokVyroby rok výroby
     * @param pocetSedadiel počet sedadiel
     * @param cena cena prenájmu za deň
     * @param dostupnost dostupnosť vozidla
     * @param vykonMotora výkon motora v kW
     * @param aktualnaKapacitaBaterie aktuálny stav batérie v %
     */
    public Elektromobil(int id, String znacka, String model, int rokVyroby,
                        int pocetSedadiel, int cena, boolean dostupnost,
                        int vykonMotora, int aktualnaKapacitaBaterie) {

        // Elektromobily majú vždy automatickú prevodovku
        super(id, znacka, model, rokVyroby, pocetSedadiel,
                cena, dostupnost, vykonMotora, TypPrevodovky.AUTOMAT);

        // Ošetrenie hodnôt batérie
        if (aktualnaKapacitaBaterie < 0) {
            this.aktualnaKapacitaBaterie = 0;
        } else if (aktualnaKapacitaBaterie > MAX_KAPACITA_BATERIE) {
            this.aktualnaKapacitaBaterie = MAX_KAPACITA_BATERIE;
        } else {
            this.aktualnaKapacitaBaterie = aktualnaKapacitaBaterie;
        }
    }

    /**
     * Vráti aktuálnu kapacitu batérie.
     *
     * @return aktuálna kapacita batérie v %
     */
    public int getAktualnaKapacitaBaterie() {
        return aktualnaKapacitaBaterie;
    }

    /**
     * Vráti maximálnu kapacitu batérie.
     *
     * @return maximálna kapacita batérie (100 %)
     */
    public int getMaximalnaKapacitaBaterie() {
        return MAX_KAPACITA_BATERIE;
    }

    /**
     * Nastaví aktuálnu kapacitu batérie.
     * Hodnota je automaticky orezaná na rozsah 0 – 100.
     *
     * @param aktualnaKapacitaBaterie nová kapacita v %
     */
    public void setAktualnaKapacitaBaterie(int aktualnaKapacitaBaterie) {
        if (aktualnaKapacitaBaterie < 0) {
            this.aktualnaKapacitaBaterie = 0;
        } else if (aktualnaKapacitaBaterie > MAX_KAPACITA_BATERIE) {
            this.aktualnaKapacitaBaterie = MAX_KAPACITA_BATERIE;
        } else {
            this.aktualnaKapacitaBaterie = aktualnaKapacitaBaterie;
        }
    }

    /**
     * Implementácia metódy z rozhrania {@link Elektricke}.
     * Nabije batériu vozidla na 100 %.
     */
    @Override
    public void nabiBaterku() {
        System.out.println("Batéria je momentálne nabitá na: " + this.aktualnaKapacitaBaterie + " %");
        setAktualnaKapacitaBaterie(MAX_KAPACITA_BATERIE);
        System.out.println("Batéria bola úspešne plne nabitá.");
    }
}
 