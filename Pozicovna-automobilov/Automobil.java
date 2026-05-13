import java.io.Serializable;

/**
 * Trieda {@code Automobil} reprezentuje osobné motorové vozidlo v požičovni.
 * <p>
 * Dedi zo všeobecnej triedy {@link Vehicle} a rozširuje ju o špecifické vlastnosti
 * ako je výkon motora a typ prevodovky.
 * </p>
 *
 * <p>
 * Táto trieda môže slúžiť ako rodičovská trieda pre konkrétne typy automobilov,
 * napríklad {@code SpalovacieAuto} alebo {@code Elektromobil}.
 * </p>
 *
 * <p>
 * Trieda implementuje rozhranie {@link Serializable}, takže objekty je možné
 * ukladať do súboru a neskôr obnoviť.
 * </p>
 */
public class Automobil extends Vehicle implements Serializable {

    /** Serializačné ID triedy */
    private static final long serialVersionUID = 1L;

    /** Výkon motora v kilowattoch (kW) */
    private int vykonMotora;

    /** Typ prevodovky (napr. MANUAL, AUTOMAT) */
    private TypPrevodovky typPrevodovky;

    /**
     * Konštruktor triedy {@code Automobil}.
     * Inicializuje všetky vlastnosti zdedené z triedy {@link Vehicle}
     * a zároveň aj vlastnosti špecifické pre automobil.
     *
     * @param id jedinečné ID vozidla
     * @param znacka značka vozidla
     * @param model model vozidla
     * @param rokVyroby rok výroby
     * @param pocetSedadiel počet sedadiel
     * @param cena cena prenájmu za deň
     * @param dostupnost dostupnosť vozidla
     * @param vykonMotora výkon motora v kW
     * @param typPrevodovky typ prevodovky
     */
    public Automobil(int id, String znacka, String model, int rokVyroby,
                     int pocetSedadiel, int cena, boolean dostupnost,
                     int vykonMotora, TypPrevodovky typPrevodovky) {

        super(id, znacka, model, rokVyroby, pocetSedadiel, cena, dostupnost);
        this.vykonMotora = vykonMotora;
        this.typPrevodovky = typPrevodovky;
    }

    /**
     * Vráti výkon motora automobilu.
     *
     * @return výkon motora v kW
     */
    public int getVykonMotora() {
        return vykonMotora;
    }

    /**
     * Nastaví výkon motora automobilu.
     *
     * @param vykonMotora nový výkon motora v kW
     */
    public void setVykonMotora(int vykonMotora) {
        this.vykonMotora = vykonMotora;
    }

    /**
     * Vráti typ prevodovky automobilu.
     *
     * @return typ prevodovky
     */
    public TypPrevodovky getTypPrevodovky() {
        return typPrevodovky;
    }

    /**
     * Nastaví typ prevodovky automobilu.
     *
     * @param typPrevodovky nový typ prevodovky
     */
    public void setTypPrevodovky(TypPrevodovky typPrevodovky) {
        this.typPrevodovky = typPrevodovky;
    }
}
