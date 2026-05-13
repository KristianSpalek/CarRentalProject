import java.io.Serializable;

/**
 * Trieda {@code Kamion} reprezentuje nákladné vozidlo s prívesom.
 * 
 * Dedičstvo: {@link Vehicle}.
 * Implementuje rozhranie {@link Spalovacie} a {@link Serializable} pre ukladanie.
 */
public class Kamion extends Vehicle implements Spalovacie, Serializable {

    private static final long serialVersionUID = 1L;

    /** Maximálny náklad v kilogramoch */
    private int maximalnyNakladVkg;

    /** Typ paliva (pevne nastavený na NAFTA) */
    private static final TypPaliva typPaliva = TypPaliva.NAFTA;

    /** Typ prívesu */
    private TypPrivesu typPrivesu;

    /** Objem palivovej nádrže v litroch */
    private int objemNadrze;

    /** Aktuálne množstvo paliva v nádrži */
    private int mnozstvoPaliva;

    /** Konštanty ceny paliva */
    public static final double CENA_BENZIN = 1.6;
    public static final double CENA_NAFTA = 1.5;

    /**
     * Konštruktor pre vytvorenie objektu Kamion.
     *
     * @param id ID vozidla
     * @param znacka Značka vozidla
     * @param model Model vozidla
     * @param rokVyroby Rok výroby
     * @param pocetSedadiel Počet sedadiel v kabíne
     * @param cena Cena prenájmu
     * @param dostupnost Dostupnosť (true = voľné, false = obsadené)
     * @param typPrivesu Typ prívesu
     * @param objemNadrze Objem palivovej nádrže
     * @param mnozstvoPaliva Aktuálne množstvo paliva v nádrži
     */
    public Kamion(int id, String znacka, String model, int rokVyroby, int pocetSedadiel, int cena, boolean dostupnost,
                  TypPrivesu typPrivesu, int objemNadrze, int mnozstvoPaliva) {
        super(id, znacka, model, rokVyroby, pocetSedadiel, cena, dostupnost);
        this.typPrivesu = typPrivesu;
        this.objemNadrze = objemNadrze;
        this.mnozstvoPaliva = Math.min(mnozstvoPaliva, objemNadrze);

        // Nastavenie maximálneho nákladu podľa typu prívesu
        setTypPrivesu(typPrivesu);
    }

    // ---------------- GETTERY ----------------
    /**
     * @return maximálny náklad v kg podľa typu prívesu
     */
    public int getMaximalnyNakladVkg() { return maximalnyNakladVkg; }

    /**
     * @return typ paliva (NAFTA)
     */
    public TypPaliva getTypPaliva() { return typPaliva; }

    /**
     * @return typ prívesu
     */
    public TypPrivesu getTypPrivesu() { return typPrivesu; }

    /**
     * @return objem palivovej nádrže v litroch
     */
    public int getObjemNadrze() { return objemNadrze; }

    /**
     * @return aktuálne množstvo paliva v nádrži
     */
    public int getMnozstvoPaliva() { return mnozstvoPaliva; }

    // ---------------- SETTERY ----------------
    /**
     * Nastaví typ prívesu a zároveň automaticky upraví maximálny náklad podľa typu.
     *
     * @param typPrivesu nový typ prívesu
     */
    public void setTypPrivesu(TypPrivesu typPrivesu) {
        this.typPrivesu = typPrivesu;
        switch (typPrivesu) {
            case CISTERNA -> this.maximalnyNakladVkg = 25000;
            case CHLADIARENSKY -> this.maximalnyNakladVkg = 22000;
            case PLACHTOVY -> this.maximalnyNakladVkg = 20000;
        }
    }

    /**
     * Nastaví objem palivovej nádrže.
     *
     * @param objemNadrze nový objem nádrže v litroch
     */
    public void setObjemNadrze(int objemNadrze) { this.objemNadrze = objemNadrze; }

    /**
     * Nastaví aktuálne množstvo paliva (maximálne do objemu nádrže).
     *
     * @param mnozstvoPaliva nové množstvo paliva
     */
    public void setMnozstvoPaliva(int mnozstvoPaliva) {
        this.mnozstvoPaliva = Math.min(mnozstvoPaliva, this.objemNadrze);
    }

    /**
     * Natankuje nádrž na maximum.
     *
     * @return natankované litre ako int
     */
    @Override
    public int natankujNadrz() {
        double trebaDotankovat = objemNadrze - mnozstvoPaliva;
        double cenaZaTankovanie = trebaDotankovat * CENA_NAFTA;

        this.mnozstvoPaliva = objemNadrze; // natankujeme na maximum
        int natankovane = (int) trebaDotankovat;

        System.out.println("Do vozidla " + getZnacka() + " " + getModel() +
                " sme dotankovali " + natankovane + " litrov za cenu " + cenaZaTankovanie + " EUR");

        return natankovane;
    }
}
