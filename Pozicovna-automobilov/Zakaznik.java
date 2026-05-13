import java.io.Serializable;

/**
 * Trieda {@code Zakaznik} reprezentuje zákazníka požičovne.
 * Uchováva základné údaje o osobe a informáciu o prenajatom vozidle.
 * Implementuje {@link Serializable} pre možnosť uloženia do súboru.
 */
public class Zakaznik implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Meno zákazníka */
    private String meno;

    /** Priezvisko zákazníka */
    private String priezvisko;

    /** Rodné číslo (jedinečný identifikátor) */
    private int rodneCislo;

    /** Prenajaté vozidlo (ak existuje) */
    private Vehicle pozicaneVozidlo;

    /** Index prenajatého vozidla v garáži, -1 ak žiadne vozidlo */
    private int pozicaneVozidloIndex = -1;

    /**
     * Konštruktor pre vytvorenie nového zákazníka.
     *
     * @param meno Meno zákazníka
     * @param priezvisko Priezvisko zákazníka
     * @param rodneCislo Rodné číslo zákazníka
     */
    public Zakaznik(String meno, String priezvisko, int rodneCislo) {
        this.meno = meno;
        this.priezvisko = priezvisko;
        this.rodneCislo = rodneCislo;
    }

    // -------------------- GETTERY --------------------

    /** @return meno zákazníka */
    public String getMeno() { return meno; }

    /** @return priezvisko zákazníka */
    public String getPriezvisko() { return priezvisko; }

    /** @return rodné číslo zákazníka */
    public int getRodneCislo() { return rodneCislo; }

    /** @return prenajaté vozidlo */
    public Vehicle getPozicaneVozidlo() { return pozicaneVozidlo; }

    /** @return index prenajatého vozidla v garáži */
    public int getPozicaneVozidloIndex() { return pozicaneVozidloIndex; }

    // -------------------- SETTERY --------------------

    /** @param meno nové meno zákazníka */
    public void setMeno(String meno) { this.meno = meno; }

    /** @param priezvisko nové priezvisko zákazníka */
    public void setPriezvisko(String priezvisko) { this.priezvisko = priezvisko; }

    /** @param rodneCislo nové rodné číslo zákazníka */
    public void setRodneCislo(int rodneCislo) { this.rodneCislo = rodneCislo; }

    /** @param pozicaneVozidlo vozidlo, ktoré si zákazník prenajal */
    public void setPozicaneVozidlo(Vehicle pozicaneVozidlo) { this.pozicaneVozidlo = pozicaneVozidlo; }

    /** @param index index prenajatého vozidla v garáži */
    public void setPozicaneVozidloIndex(int index) { this.pozicaneVozidloIndex = index; }

    /**
     * Vypíše informácie o zákazníkovi a prenajatom vozidle.
     */
    public void vypisZakaznika() {
        System.out.println("----- Informácie o zákazníkovi -----");
        System.out.println("Meno: " + meno);
        System.out.println("Priezvisko: " + priezvisko);
        System.out.println("Rodné číslo: " + rodneCislo);

        if (pozicaneVozidlo != null) {
            System.out.println("Prenajaté vozidlo:");
            System.out.println("  Typ vozidla: " + pozicaneVozidlo.getClass().getSimpleName());
            System.out.println("  Značka: " + pozicaneVozidlo.getZnacka());
            System.out.println("  Model: " + pozicaneVozidlo.getModel());
            System.out.println("  Dostupnosť: " + (pozicaneVozidlo.getDostupnost() ? "dostupné" : "prenajaté"));
        } else {
            System.out.println("Momentálne nemá žiadne vozidlo prenajaté.");
        }
        System.out.println("------------------------------------");
    }

    /**
     * Vypočíta cenu prenájmu pre daný počet dní.
     *
     * @param pocetDni počet dní prenájmu
     * @return celková cena prenájmu
     */
    public int vypocitajCenu(int pocetDni) {
        if (pozicaneVozidlo == null) return 0;
        int cena = pocetDni * pozicaneVozidlo.getCena();
        System.out.println("Na zaplatenie musíte uhradiť: " + cena + " EUR");
        return cena;
    }

    /**
     * Hashcode zákazníka je založený na rodnom čísle.
     * @return hash kód
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(rodneCislo);
    }

    /**
     * Porovnáva zákazníkov podľa rodného čísla.
     * @param obj iný objekt
     * @return true ak rodné čísla sú rovnaké
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Zakaznik)) return false;
        Zakaznik z = (Zakaznik) obj;
        return this.rodneCislo == z.rodneCislo;
    }
}
