import java.io.Serializable;

/**
 * Trieda reprezentuje motorku ako spaľovacie motorové vozidlo.
 * <p>
 * Dedi od triedy {@link Vehicle} a implementuje rozhranie {@link Spalovacie}.
 * Motorka má vždy 2 sedadlá a používa výlučne benzín.
 */
public class Motorka extends Vehicle implements Spalovacie, Serializable {

    /** Serializačné ID */
    private static final long serialVersionUID = 1L;

    /** Maximálny objem nádrže motorky v litroch */
    private int objemNadrze;

    /** Aktuálne množstvo paliva v nádrži (v litroch) */
    private int mnozstvoPaliva;

    /** Výkon motora v kW */
    private int vykonMotora;

    /** Typ paliva je pevne nastavený na BENZÍN */
    private static final TypPaliva typPaliva = TypPaliva.BENZIN;

    /**
     * Konštruktor pre vytvorenie objektu motorky.
     *
     * @param id ID vozidla
     * @param znacka značka motorky
     * @param model model motorky
     * @param rokVyroby rok výroby
     * @param cena cena prenájmu
     * @param dostupnost dostupnosť motorky
     * @param objemNadrze maximálny objem nádrže v litroch
     * @param mnozstvoPaliva aktuálne množstvo paliva
     * @param vykonMotora výkon motora v kW
     */
    public Motorka(int id, String znacka, String model, int rokVyroby,
                   int cena, boolean dostupnost,
                   int objemNadrze, int mnozstvoPaliva, int vykonMotora) {

        // Motorka má vždy 2 sedadlá
        super(id, znacka, model, rokVyroby, 2, cena, dostupnost);

        this.objemNadrze = objemNadrze;
        this.mnozstvoPaliva = Math.min(mnozstvoPaliva, objemNadrze);
        this.vykonMotora = vykonMotora;
    }

    /**
     * Získa maximálny objem nádrže.
     *
     * @return objem nádrže v litroch
     */
    public int getObjemNadrze() {
        return this.objemNadrze;
    }

    /**
     * Získa aktuálne množstvo paliva.
     *
     * @return množstvo paliva v litroch
     */
    public int getMnozstvoPaliva() {
        return this.mnozstvoPaliva;
    }

    /**
     * Získa výkon motora.
     *
     * @return výkon motora v kW
     */
    public int getVykonMotora() {
        return this.vykonMotora;
    }

    /**
     * Získa typ paliva (vždy BENZÍN).
     *
     * @return typ paliva
     */
    public static TypPaliva getTypPaliva() {
        return typPaliva;
    }

    /**
     * Nastaví maximálny objem nádrže.
     *
     * @param objemNadrze nový objem nádrže v litroch
     */
    public void setObjemNadrze(int objemNadrze) {
        this.objemNadrze = objemNadrze;
    }

    /**
     * Nastaví množstvo paliva v nádrži.
     * Hodnota nesmie presiahnuť maximálny objem nádrže.
     *
     * @param mnozstvoPaliva množstvo paliva v litroch
     */
    public void setMnozstvoPaliva(int mnozstvoPaliva) {
        this.mnozstvoPaliva = Math.min(mnozstvoPaliva, this.objemNadrze);
    }

    /**
     * Nastaví výkon motora.
     *
     * @param vykonMotora výkon v kW
     */
    public void setVykonMotora(int vykonMotora) {
        this.vykonMotora = vykonMotora;
    }

    /**
     * Natankuje nádrž motorky na maximálnu kapacitu.
     * Cena sa vypočíta na základe ceny benzínu.
     *
     * @return počet natankovaných litrov
     */
    @Override
    public int natankujNadrz() {

        double trebaDotankovat = objemNadrze - mnozstvoPaliva;
        double cenaZaTankovanie = trebaDotankovat * CENA_BENZIN;

        this.mnozstvoPaliva = objemNadrze;
        int natankovane = (int) trebaDotankovat;

        System.out.println("Do vozidla " + getZnacka() + " " + getModel()
                + " sme dotankovali " + natankovane
                + " litrov za cenu " + cenaZaTankovanie + " EUR");

        return natankovane;
    }
}
