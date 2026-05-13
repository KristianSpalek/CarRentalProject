import java.util.Scanner;
import java.io.*;

/**
 * Trieda Garaz reprezentuje parkovisko / požičovňu vozidiel.
 * Obsahuje pole rôznych typov vozidiel (autá, motocykle, kamióny, bicykle, e-biky).
 * 
 * Umožňuje:
 * - vypísať všetky vozidlá v garáži
 * - získať iba voľné (dostupné) vozidlá
 * - vypísať podrobnosti o konkrétnom vozidle
 * - prenajať alebo vrátiť vozidlo
 * - vypísať vozidlá podľa typu
 * 
 * Maximálna kapacita garáže je 20 vozidiel.
 * 
 * dostupnost - false = obsadené, true = dostupné
 * 
 * Autor: (tu doplni meno)
 */
public class Garaz implements Serializable {

    /** Pole vozidiel v garáži (maximálne 20 objektov). */
    private Vehicle[] garaz = new Vehicle[20];

    // -------------------- KONŠTRUKTOR --------------------

    /**
     * Konštruktor triedy Garaz.
     * Inicializuje a vytvára 20 vozidiel rôznych typov.
     */
    public Garaz() {
        // Elektromobily
        garaz[0] = new Elektromobil(101, "Tesla", "Model S", 2023, 5, 55, true, 250, 100);
        garaz[1] = new Elektromobil(102, "Tesla", "Model X", 2022, 5, 65, true, 275, 100);
        garaz[2] = new Elektromobil(103, "Mercedes", "EQS", 2024, 5, 102, true, 310, 100);
        garaz[3] = new Elektromobil(104, "BMW", "i4", 2023, 5, 70, true, 250, 100);

        // Spalovacie autá
        garaz[4] = new SpalovacieAuto(105, "Skoda", "Octavia", 2020, 5, 30, true,
                110, TypPrevodovky.MANUAL, 50, 20, TypPaliva.BENZIN);
        garaz[5] = new SpalovacieAuto(106, "BMW", "X5", 2021, 5, 60, true,
                210, TypPrevodovky.AUTOMAT, 80, 50, TypPaliva.NAFTA);
        garaz[6] = new SpalovacieAuto(107, "Audi", "A4", 2019, 5, 40, true,
                150, TypPrevodovky.MANUAL, 60, 30, TypPaliva.BENZIN);
        garaz[7] = new SpalovacieAuto(108, "Ford", "Focus", 2021, 5, 35, true,
                120, TypPrevodovky.MANUAL, 55, 30, TypPaliva.BENZIN);

        // Motorky
        garaz[8] = new Motorka(109, "Honda", "CB500", 2021, 40, true, 15, 10, 50);
        garaz[9] = new Motorka(110, "Yamaha", "MT-07", 2022, 40, true, 14, 8, 55);
        garaz[10] = new Motorka(111, "Kawasaki", "Ninja 650", 2023, 40, true, 16, 12, 65);
        garaz[11] = new Motorka(112, "Suzuki", "GSX-R750", 2023, 40, true, 17, 12, 70);

        // Kamióny
        garaz[12] = new Kamion(113, "Volvo", "FH16", 2020, 2, 120, true,
                TypPrivesu.CISTERNA, 300, 150);
        garaz[13] = new Kamion(114, "Scania", "R500", 2019, 2, 100, true,
                TypPrivesu.PLACHTOVY, 250, 100);
        garaz[14] = new Kamion(115, "Mercedes", "Actros", 2021, 2, 130, true,
                TypPrivesu.CHLADIARENSKY, 280, 120);

        // Bicykle
        garaz[15] = new Bike(116, "Trek", "Marlin 7", 2023, 15, true,
                TypBicykla.HORSKY, 21, true);
        garaz[16] = new Bike(117, "Specialized", "Sirrus", 2022, 12, true,
                TypBicykla.MESTSKY, 18, false);
        garaz[17] = new Bike(118, "Cube", "Nature Pro", 2023, 10, true,
                TypBicykla.MESTSKY, 20, true);

        // E-biky
        garaz[18] = new Ebike(119, "Giant", "Explore E+", 2023, 25, true,
                TypBicykla.MESTSKY, 50);
        garaz[19] = new Ebike(120, "Specialized", "Turbo Vado", 2022, 28, true,
                TypBicykla.MESTSKY, 60);
    }

    // -------------------- GETTERY --------------------

    /**
     * Vráti pole všetkých dostupných (voľných) vozidiel.
     * @return pole dostupných vozidiel
     */
    public Vehicle[] getVolneVehicle() {
        int pocetVolnych = 0;
        for (Vehicle v : garaz) {
            if (v != null && v.getDostupnost()) pocetVolnych++;
        }

        Vehicle[] dostupneVozidla = new Vehicle[pocetVolnych];
        int poradie = 0;
        for (Vehicle v : garaz) {
            if (v != null && v.getDostupnost()) {
                dostupneVozidla[poradie++] = v;
            }
        }
        return dostupneVozidla;
    }

    /**
     * Vráti pole všetkých obsadených (nedostupných) vozidiel.
     * @return pole obsadených vozidiel
     */
    public Vehicle[] getObsadeneVehicle() {
        int pocetObsadenych = 0;
        for (Vehicle v : garaz) {
            if (v != null && !v.getDostupnost()) pocetObsadenych++;
        }

        Vehicle[] obsadene = new Vehicle[pocetObsadenych];
        int poradie = 0;
        for (Vehicle v : garaz) {
            if (v != null && !v.getDostupnost()) {
                obsadene[poradie++] = v;
            }
        }
        return obsadene;
    }

    /**
     * Skontroluje dostupnosť vozidla na danom indexe.
     * @param index index vozidla
     * @return true = dostupné, false = obsadené alebo neexistuje
     */
    public boolean kontrolaDostupnosti(int index) {
        if (garaz[index] == null) return false;
        return garaz[index].getDostupnost();
    }

    // -------------------- SETTERY --------------------

    /**
     * Nastaví dostupnosť vozidla na danom indexe.
     * @param index index vozidla
     * @param dostupnost true = dostupné, false = obsadené
     */
    public void setDostupnost(int index, boolean dostupnost) {
        Vehicle v = garaz[index];
        if (v == null) {
            System.out.println("Na tomto mieste nie je vozidlo.");
            return;
        }
        v.setDostupnost(dostupnost);
        System.out.println("Vozidlo " + v.getZnacka() + " modelu " + v.getModel() +
                (dostupnost ? " je dostupné" : " je nedostupné"));
    }

    // -------------------- VÝPISY --------------------
    /** Vypíše všetky dostupné vozidlá spolu s indexom v garáži. */
    public void vypisVolneVehicleSIndexom() {
    Vehicle[] volne = getVolneVehicle();
    System.out.println("Dostupné vozidlá:");
    for (int i = 0; i < garaz.length; i++) {
        Vehicle v = garaz[i];
        if (v != null && v.getDostupnost()) {
            System.out.println("Index: " + i);
            vypisZakladneInfo(v);
        }
    }
    }

    /** Vypíše všetky vozidlá v garáži spolu s indexom v poli. */
    public void vypisVsetkyVehicleSIndexom() {
    System.out.println("Všetky vozidlá v garáži:");
    for (int i = 0; i < garaz.length; i++) {
        Vehicle v = garaz[i];
        if (v != null) {
            System.out.println("Index: " + i);
            vypisZakladneInfo(v);
        }
    }
    }
    
    /** Vypíše základné informácie o vozidle. */
    public void vypisZakladneInfo(Vehicle v) {
        if (v == null) {
            System.out.println("Toto vozidlo neexistuje.");
            return;
        }
        System.out.println("---------------");
        System.out.println("Typ vozidla: " + v.getClass().getSimpleName());
        System.out.println("ID vozidla: " + v.getId());
        System.out.println("Značka: " + v.getZnacka());
        System.out.println("Model: " + v.getModel());
        System.out.println("Rok výroby: " + v.getRokVyroby());
        System.out.println("Dostupnosť: " + (v.getDostupnost() ? "dostupné" : "nedostupné"));
        System.out.println("---------------");
    }

    /** Vypíše všetky vozidlá v garáži. */
    public void vypisVsetkyVehicle() {
        for (Vehicle v : garaz) {
            if (v != null) vypisZakladneInfo(v);
        }
    }

    /** Vypíše všetky dostupné vozidlá. */
    public void vypisVolneVehicle() {
        for (Vehicle v : getVolneVehicle()) {
            vypisZakladneInfo(v);
        }
    }

    /** Vypíše všetky obsadené vozidlá. */
    public void vypisObsadeneVehicle() {
        for (Vehicle v : getObsadeneVehicle()) {
            vypisZakladneInfo(v);
        }
    }

    /** Vypíše informácie o konkrétnom vozidle podľa indexu, vrátane špecifických údajov. */
    public void vypisKonkretneVehicle(int index) {
        Vehicle v = garaz[index];
        if (v == null) {
            System.out.println("Na tomto parkovacom mieste nie je žiadne vozidlo.");
            return;
        }

        vypisZakladneInfo(v);

        // Špecifické údaje podľa typu
        if (v instanceof Elektromobil e) {
            System.out.println("Výkon motora: " + e.getVykonMotora());
            System.out.println("Aktuálna kapacita batérie: " + e.getAktualnaKapacitaBaterie());
            System.out.println("Maximálna kapacita batérie: " + e.getMaximalnaKapacitaBaterie());
        } else if (v instanceof SpalovacieAuto s) {
            System.out.println("Výkon motora: " + s.getVykonMotora());
            System.out.println("Typ prevodovky: " + s.getTypPrevodovky());
            System.out.println("Objem nádrže: " + s.getObjemNadrze());
            System.out.println("Množstvo paliva: " + s.getMnozstvoPaliva());
            System.out.println("Typ paliva: " + s.getTypPaliva());
        } else if (v instanceof Motorka m) {
            System.out.println("Výkon motora: " + m.getVykonMotora());
            System.out.println("Objem nádrže: " + m.getObjemNadrze());
            System.out.println("Množstvo paliva: " + m.getMnozstvoPaliva());
            System.out.println("Typ paliva: " + m.getTypPaliva());
        } else if (v instanceof Kamion k) {
            System.out.println("Maximálny náklad: " + k.getMaximalnyNakladVkg());
            System.out.println("Typ prívesu: " + k.getTypPrivesu());
            System.out.println("Objem nádrže: " + k.getObjemNadrze());
            System.out.println("Množstvo paliva: " + k.getMnozstvoPaliva());
            System.out.println("Typ paliva: " + k.getTypPaliva());
        } else if (v instanceof Bike b) {
            System.out.println("Typ bicykla: " + b.getTypBicykla());
            System.out.println("Počet prevodov: " + b.getPocetPrevodov());
            System.out.println("Odpruženie: " + (b.isOdpruzenie() ? "áno" : "nie"));
        } else if (v instanceof Ebike eb) {
            System.out.println("Typ bicykla: " + eb.getTypBicykla());
            System.out.println("Kapacita batérie: " + eb.getAktualnaKapacitaBaterie());
        }
        System.out.println("---------------");
    }

    /** Vypíše vozidlá podľa typu (AUTOMOBIL, MOTORKA, BICYKEL, KAMION). */
    public void vypisVehiclePodlaTypu(TypVehicle typVehicle) {
        for (Vehicle v : garaz) {
            if (v == null) continue;
            switch (typVehicle) {
                case AUTOMOBIL -> {
                    if (v instanceof Automobil) vypisZakladneInfo(v);
                }
                case MOTORKA -> {
                    if (v instanceof Motorka) vypisZakladneInfo(v);
                }
                case BICYKEL -> {
                    if (v instanceof Bicykel) vypisZakladneInfo(v);
                }
                case KAMION -> {
                    if (v instanceof Kamion) vypisZakladneInfo(v);
                }
            }
        }
    }

    // -------------------- LOGIKA / OPERÁCIE --------------------

    /** Prenajme vozidlo, ak je dostupné. */
    public void prenajatieVehicle(int index, Zakaznik zakaznik) 
    {
    Vehicle v = garaz[index];

    if (v == null)
    {
        System.out.println("Na tomto mieste nie je žiadne vozidlo.");
        return;
    }

    if (kontrolaDostupnosti(index)) 
    { 
        System.out.println("Prenajímam vám vozidlo:");
        vypisKonkretneVehicle(index);

        v.setDostupnost(false);              
        zakaznik.setPozicaneVozidlo(v);      

    } 
    else 
    {
        System.out.println("Vozidlo " + v.getZnacka() + " " + v.getModel() + " je už prenajaté");
    }
    }

    /** Vráti vozidlo, ak je obsadené. */
    public void vratenieVehicle(int index, Zakaznik zakaznik) {
    Vehicle v = garaz[index];

    if (v == null) 
        {
        System.out.println("Na tomto mieste nie je žiadne vozidlo.");
        return;
        }

    if (kontrolaDostupnosti(index))
        { 
        System.out.println("Vozidlo " + v.getZnacka() + " " + v.getModel() + " nemá nikto prenajaté");
        } 
    else
        {
        System.out.println("Vrátate vozidlo:");
        vypisKonkretneVehicle(index);

        v.setDostupnost(true);            
        zakaznik.setPozicaneVozidlo(null); 
        }
    }
    
    
    public Vehicle getVehicle(int index)
    {
    if (index < 0 || index >= garaz.length) {
        System.out.println("Neplatný index.");
        return null;
    }
    return garaz[index];
    }
    
    
    public void zaplateniePrenajmu(int pocetDni, Vehicle vozidlo) {
    int zaplatene = 0;
    int naZaplatenie = pocetDni * vozidlo.getCena();
    Scanner sc = new Scanner(System.in);

    while (zaplatene < naZaplatenie)
    {
        System.out.println("Na zaplatenie zostáva: " + (naZaplatenie - zaplatene) + " EUR");
        System.out.print("Zadajte sumu na zaplatenie: ");

        if (!sc.hasNextInt())
        {
            System.out.println("Zadajte platnú kladnú sumu!");
            sc.next();
            continue;
        }

        int navysenie = sc.nextInt();

        if (navysenie <= 0) 
        {
            System.out.println("Zadajte kladnú sumu!");
            continue;
        }

        zaplatene += navysenie;
    }

    System.out.println("Platba dokončená! Celková zaplatená suma: " + zaplatene + " EUR");
    if (zaplatene > naZaplatenie) {System.out.println("dakujeme za tip");}
    }
    
     // -------------------- UKLADANIE / NACITANIE --------------------

    /** Uloží garáž do súboru */
    public void saveToFile(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
            System.out.println("Garáž uložená do súboru: " + filename);
        } catch (IOException e) {
            System.out.println("Chyba pri ukladaní garáže: " + e.getMessage());
        }
    }

    /** Načíta garáž zo súboru, ak súbor neexistuje, vytvorí novú garáž */
    public static Garaz loadFromFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (Garaz) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Chyba pri načítaní garáže: " + e.getMessage());
            return new Garaz();
        }
    }
}
        
