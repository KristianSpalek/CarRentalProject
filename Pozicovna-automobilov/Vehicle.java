import java.io.Serializable;

/**
 * Abstraktná trieda {@code Vehicle} reprezentuje všeobecné vozidlo v systéme požičovne.
 * <p>
 * Obsahuje základné vlastnosti spoločné pre všetky typy vozidiel
 * (automobil, motorka, bicykel, kamión a pod.).
 * Slúži ako rodičovská trieda pre všetky konkrétne typy vozidiel.
 * </p>
 *
 * <p>
 * Trieda implementuje rozhranie {@link Serializable}, vďaka čomu môže byť
 * objekt uložený do súboru a následne obnovený (načítaný).
 * </p>
 */
public abstract class Vehicle implements Serializable {

    /** Serializačné ID – dôležité pri ukladaní a načítaní objektu zo súboru */
    private static final long serialVersionUID = 1L;

    /** Jedinečný identifikátor vozidla */
    private int id;

    /** Značka vozidla (napr. Škoda, BMW, Yamaha...) */
    private String znacka;

    /** Model vozidla (napr. Octavia, X5, R1...) */
    private String model;

    /** Rok výroby vozidla */
    private int rokVyroby;

    /** Počet sedadiel (pri bicykli zvyčajne 1) */
    private int pocetSedadiel;

    /** Cena prenájmu za jeden deň (v eurách) */
    private int cena;

    /** 
     * Dostupnosť vozidla
     * true = dostupné
     * false = aktuálne prenajaté
     */
    private boolean dostupnost;

    /**
     * Konštruktor triedy {@code Vehicle}.
     * Slúži na inicializáciu všetkých základných vlastností vozidla.
     *
     * @param id jedinečné ID vozidla
     * @param znacka značka vozidla
     * @param model model vozidla
     * @param rokVyroby rok výroby vozidla
     * @param pocetSedadiel počet sedadiel
     * @param cena cena prenájmu za deň
     * @param dostupnost dostupnosť vozidla
     */
    public Vehicle(int id, String znacka, String model, int rokVyroby, int pocetSedadiel, int cena, boolean dostupnost) {
        this.id = id;
        this.znacka = znacka;
        this.model = model;
        this.rokVyroby = rokVyroby;
        this.pocetSedadiel = pocetSedadiel;
        this.cena = cena;
        this.dostupnost = dostupnost;
    }

    /**
     * Vráti ID vozidla.
     *
     * @return ID vozidla
     */
    public int getId() {
        return id;
    }

    /**
     * Nastaví nové ID vozidla.
     *
     * @param id nové ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Vráti značku vozidla.
     *
     * @return značka vozidla
     */
    public String getZnacka() {
        return znacka;
    }

    /**
     * Nastaví značku vozidla.
     *
     * @param znacka nová značka
     */
    public void setZnacka(String znacka) {
        this.znacka = znacka;
    }

    /**
     * Vráti model vozidla.
     *
     * @return model vozidla
     */
    public String getModel() {
        return model;
    }

    /**
     * Nastaví model vozidla.
     *
     * @param model nový model
     */
    public void setModel(String model) {
        this.model = model;
    }

    /**
     * Vráti rok výroby vozidla.
     *
     * @return rok výroby
     */
    public int getRokVyroby() {
        return rokVyroby;
    }

    /**
     * Nastaví rok výroby vozidla.
     *
     * @param rokVyroby nový rok výroby
     */
    public void setRokVyroby(int rokVyroby) {
        this.rokVyroby = rokVyroby;
    }

    /**
     * Vráti počet sedadiel.
     *
     * @return počet sedadiel
     */
    public int getPocetSedadiel() {
        return pocetSedadiel;
    }

    /**
     * Nastaví počet sedadiel.
     *
     * @param pocetSedadiel nový počet sedadiel
     */
    public void setPocetSedadiel(int pocetSedadiel) {
        this.pocetSedadiel = pocetSedadiel;
    }

    /**
     * Vráti cenu prenájmu za deň.
     *
     * @return cena prenájmu
     */
    public int getCena() {
        return cena;
    }

    /**
     * Nastaví cenu prenájmu za deň.
     *
     * @param cena nová cena
     */
    public void setCena(int cena) {
        this.cena = cena;
    }

    /**
     * Zistí, či je vozidlo dostupné.
     *
     * @return true ak je dostupné, inak false
     */
    public boolean getDostupnost() {
        return dostupnost;
    }

    /**
     * Nastaví dostupnosť vozidla.
     *
     * @param dostupnost true = dostupné, false = obsadené
     */
    public void setDostupnost(boolean dostupnost) {
        this.dostupnost = dostupnost;
    }

}
