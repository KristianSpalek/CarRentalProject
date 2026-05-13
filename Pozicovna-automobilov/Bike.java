import java.io.Serializable;

/**
 * Trieda Bike reprezentuje klasický bicykel (neelektrický).
 * Dedičstvo: Bike je podtrieda Bicykel a implementuje Serializable.
 */
public class Bike extends Bicykel implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Počet prevodov bicykla */
    private int pocetPrevodov;

    /** Má bicykel odpruženie? */
    private boolean odpruzenie;

    /**
     * Konštruktor Bike.
     *
     * @param id ID bicykla
     * @param znacka Značka
     * @param model Model
     * @param rokVyroby Rok výroby
     * @param cena Cena prenájmu
     * @param dostupnost Dostupnosť
     * @param typBicykla Typ bicykla
     * @param pocetPrevodov Počet prevodov
     * @param odpruzenie Odpruženie (true/false)
     */
    public Bike(int id, String znacka, String model, int rokVyroby, int cena, boolean dostupnost,
                TypBicykla typBicykla, int pocetPrevodov, boolean odpruzenie) {
        super(id, znacka, model, rokVyroby, cena, dostupnost, typBicykla);
        this.pocetPrevodov = pocetPrevodov;
        this.odpruzenie = odpruzenie;
    }

    /** Getter počtu prevodov */
    public int getPocetPrevodov() {
        return pocetPrevodov;
    }

    /** Setter počtu prevodov */
    public void setPocetPrevodov(int pocetPrevodov) {
        this.pocetPrevodov = pocetPrevodov;
    }

    /** Getter odpruženia */
    public boolean isOdpruzenie() {
        return odpruzenie;
    }

    /** Setter odpruženia */
    public void setOdpruzenie(boolean odpruzenie) {
        this.odpruzenie = odpruzenie;
    }
}
