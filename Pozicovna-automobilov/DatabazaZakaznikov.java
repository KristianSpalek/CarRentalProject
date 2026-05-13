import java.io.*;

/**
 * Trieda DatabazaZakaznikov uchováva zákazníkov požičovne.
 * Umožňuje pridávanie, odstraňovanie, registráciu, vypisovanie a ukladanie/načítanie zo súboru.
 */
public class DatabazaZakaznikov implements Serializable {

    private static final long serialVersionUID = 1L;

    private Zakaznik[] zoznam = new Zakaznik[100];
    private int pocetZakaznikov = 0;
    private static final int MaxPocet = 100;

    public DatabazaZakaznikov() {}

    /** Pridá zákazníka, ak ešte nie je zaregistrovaný */
    public void pridajZakaznika(Zakaznik zakaznik) {
        if (pocetZakaznikov >= MaxPocet) {
            System.out.println("Nie je možné prihlásiť nového zákazníka – maximálny počet dosiahnutý.");
            return;
        }

        if (zakaznikExistuje(zakaznik)) {
            System.out.println("Zákazník je už registrovaný.");
            return;
        }

        zoznam[pocetZakaznikov] = zakaznik;
        pocetZakaznikov++;
        System.out.println("Zákazník " + zakaznik.getMeno() + " " + zakaznik.getPriezvisko() + " bol úspešne pridaný.");
    }

    /** Skontroluje, či zákazník už existuje */
    private boolean zakaznikExistuje(Zakaznik zakaznik) {
        for (int i = 0; i < pocetZakaznikov; i++) {
            if (zoznam[i].equals(zakaznik)) return true;
        }
        return false;
    }

    /** Registrácia nového zákazníka podľa údajov */
    public void registraciaZakaznika(String meno, String priezvisko, int rodneCislo) {
        Zakaznik zakaznik = new Zakaznik(meno, priezvisko, rodneCislo);
        pridajZakaznika(zakaznik);
    }

    /** Vráti zákazníka podľa indexu */
    public Zakaznik getZakaznik(int index) {
        if (index < 0 || index >= pocetZakaznikov) return null;
        return zoznam[index];
    }

    /** Vypíše všetkých registrovaných zákazníkov */
    public void vypisovanieZoznamu() {
        if (pocetZakaznikov == 0) {
            System.out.println("Žiadni registrovaní zákazníci.");
            return;
        }

        for (int i = 0; i < pocetZakaznikov; i++) {
            System.out.println("Index: " + i);
            zoznam[i].vypisZakaznika();
        }
    }

    /** Počet aktuálnych zákazníkov */
    public int getPocetZakaznikov() {
        return pocetZakaznikov;
    }

    // ----------------- ODVODNÉ FUNKCIE -----------------

    /**
     * Odstráni zákazníka podľa indexu.
     * Ak má zákazník prenajaté vozidlo, vozidlo sa vráti.
     */
    public void odstranZakaznika(int index, Garaz garaz) {
        if (index < 0 || index >= pocetZakaznikov) {
            System.out.println("Neplatný index zákazníka.");
            return;
        }

        Zakaznik zakaznik = zoznam[index];
        Vehicle vozidlo = zakaznik.getPozicaneVozidlo();

        if (vozidlo != null) {
            // Nájdeme index vozidla v garáži a vrátime ho
            for (int i = 0; i < 20; i++) {
                if (garaz.getVehicle(i) == vozidlo) {
                    garaz.vratenieVehicle(i, zakaznik);
                    break;
                }
            }
        }

        // Posunieme všetkých zákazníkov o jedno miesto dopredu
        for (int i = index; i < pocetZakaznikov - 1; i++) {
            zoznam[i] = zoznam[i + 1];
        }
        zoznam[pocetZakaznikov - 1] = null;
        pocetZakaznikov--;

        System.out.println("Zákazník " + zakaznik.getMeno() + " " + zakaznik.getPriezvisko() + " bol odstránený.");
    }

    /** Odstráni zákazníka podľa rodného čísla */
    public void odstranZakaznikaPodlaRodnehoCisla(int rodneCislo, Garaz garaz) {
        for (int i = 0; i < pocetZakaznikov; i++) {
            if (zoznam[i].getRodneCislo() == rodneCislo) {
                odstranZakaznika(i, garaz);
                return;
            }
        }
        System.out.println("Zákazník s rodným číslom " + rodneCislo + " neexistuje.");
    }

    // ----------------- UKLADANIE / NACITANIE -----------------

    /** Uloží databázu zákazníkov do súboru */
    public void saveToFile(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
            System.out.println("Databáza zákazníkov uložená do súboru " + filename);
        } catch (IOException e) {
            System.out.println("Chyba pri ukladaní databázy: " + e.getMessage());
        }
    }

    /** Načíta databázu zákazníkov zo súboru */
    public static DatabazaZakaznikov loadFromFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (DatabazaZakaznikov) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Chyba pri načítaní databázy: " + e.getMessage());
            return new DatabazaZakaznikov();
        }
    }
}
