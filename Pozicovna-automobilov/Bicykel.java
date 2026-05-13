import java.io.Serializable;

/**
 * Abstraktná trieda {@code Bicykel} reprezentuje bicykel v požičovni.
 * 
 * Je potomkom triedy {@link Vehicle} a implementuje rozhranie {@link Serializable}.
 */
public abstract class Bicykel extends Vehicle implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 
     * Typ bicykla (napr. CESTNY, HORSKY, ELEKTRICKY...) 
     */
    private TypBicykla typBicykla;

    /**
     * Konštruktor triedy Bicykel.
     *
     * @param id ID bicykla
     * @param znacka značka bicykla
     * @param model model bicykla
     * @param rokVyroby rok výroby
     * @param cena cena za prenájom
     * @param dostupnost dostupnosť bicykla
     * @param typBicykla typ bicykla
     */
    public Bicykel(int id, String znacka, String model, int rokVyroby,
                   int cena, boolean dostupnost, TypBicykla typBicykla) {

        super(id, znacka, model, rokVyroby, 1, cena, dostupnost);
        this.typBicykla = typBicykla;
    }

    /**
     * Vráti typ bicykla.
     *
     * @return typ bicykla
     */
    public TypBicykla getTypBicykla() {
        return this.typBicykla;
    }

    /**
     * Nastaví typ bicykla.
     *
     * @param typBicykla nový typ bicykla
     */
    public void setTypBicykla(TypBicykla typBicykla) {
        this.typBicykla = typBicykla;
    }
}
