import java.io.Serializable;

/**
 * Trieda reprezentuje spaľovacie motorové vozidlo.
 * <p>
 * Dedi od triedy {@link Automobil} a implementuje rozhranie {@link Spalovacie}.
 * Obsahuje informácie o nádrži, palive a umožňuje jej natankovanie.
 */
public class SpalovacieAuto extends Automobil implements Spalovacie, Serializable {

    /** Serializačné ID */
    private static final long serialVersionUID = 1L;

    /** Cena benzínu za 1 liter (v eurách) */
    public static final double CENA_BENZIN = 1.6;

    /** Cena nafty za 1 liter (v eurách) */
    public static final double CENA_NAFTA = 1.5;

    /** Maximálny objem nádrže v litroch */
    private double objemNadrze;

    /** Aktuálne množstvo paliva v nádrži (v litroch) */
    private double mnozstvoPaliva;

    /** Typ paliva (BENZIN alebo NAFTA) */
    private TypPaliva typPaliva;

    /**
     * Konštruktor triedy SpalovacieAuto.
     *
     * @param id ID vozidla
     * @param znacka značka vozidla
     * @param model model vozidla
     * @param rokVyroby rok výroby
     * @param pocetSedadiel počet sedadiel
     * @param cena cena prenájmu
     * @param dostupnost dostupnosť vozidla
     * @param vykonMotora výkon motora v kW
     * @param typPrevodovky typ prevodovky
     * @param objemNadrze maximálny objem nádrže v litroch
     * @param mnozstvoPaliva aktuálne množstvo paliva
     * @param typPaliva typ paliva (BENZIN alebo NAFTA)
     */
    public SpalovacieAuto(int id, String znacka, String model, int rokVyroby,
                          int pocetSedadiel, int cena, boolean dostupnost,
                          int vykonMotora, TypPrevodovky typPrevodovky,
                          double objemNadrze, double mnozstvoPaliva, TypPaliva typPaliva) {

        super(id, znacka, model, rokVyroby, pocetSedadiel, cena, dostupnost,
              vykonMotora, typPrevodovky);

        this.objemNadrze = objemNadrze;
        this.mnozstvoPaliva = Math.min(mnozstvoPaliva, objemNadrze);
        this.typPaliva = typPaliva;
    }

    /**
     * Získa maximálny objem nádrže.
     *
     * @return objem nádrže v litroch
     */
    public double getObjemNadrze() {
        return objemNadrze;
    }

    /**
     * Získa aktuálne množstvo paliva.
     *
     * @return množstvo paliva v litroch
     */
    public double getMnozstvoPaliva() {
        return mnozstvoPaliva;
    }

    /**
     * Získa typ paliva.
     *
     * @return typ paliva (BENZIN alebo NAFTA)
     */
    public TypPaliva getTypPaliva() {
        return typPaliva;
    }

    /**
     * Nastaví maximálny objem nádrže.
     *
     * @param objemNadrze nový objem nádrže v litroch
     */
    public void setObjemNadrze(double objemNadrze) {
        this.objemNadrze = objemNadrze;
    }

    /**
     * Nastaví aktuálne množstvo paliva,
     * pričom hodnota nesmie presiahnuť kapacitu nádrže.
     *
     * @param mnozstvoPaliva množstvo paliva v litroch
     */
    public void setMnozstvoPaliva(double mnozstvoPaliva) {
        this.mnozstvoPaliva = Math.min(mnozstvoPaliva, this.objemNadrze);
    }

    /**
     * Nastaví typ paliva.
     *
     * @param typPaliva typ paliva (BENZIN alebo NAFTA)
     */
    public void setTypPaliva(TypPaliva typPaliva) {
        this.typPaliva = typPaliva;
    }

    /**
     * Natankuje nádrž na maximálnu kapacitu podľa typu paliva.
     *
     * @return počet natankovaných litrov (zaokrúhlené na int)
     * @throws IllegalArgumentException ak je zadaný neznámy typ paliva
     */
    @Override
    public int natankujNadrz() {

        double trebaDotankovat = objemNadrze - mnozstvoPaliva;
        double cenaZaTankovanie;

        switch (typPaliva) {
            case BENZIN -> cenaZaTankovanie = trebaDotankovat * CENA_BENZIN;
            case NAFTA  -> cenaZaTankovanie = trebaDotankovat * CENA_NAFTA;
            default     -> throw new IllegalArgumentException("Neznámy typ paliva");
        }

        this.mnozstvoPaliva = objemNadrze;
        int natankovane = (int) trebaDotankovat;

        System.out.println("Do vozidla " + getZnacka() + " " + getModel() +
                " sme dotankovali " + natankovane +
                " litrov za cenu " + cenaZaTankovanie + " EUR");

        return natankovane;
    }
}
