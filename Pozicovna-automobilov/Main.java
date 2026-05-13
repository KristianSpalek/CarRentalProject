import java.util.Scanner;
import java.util.Random;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Garaz garaz = Garaz.loadFromFile("garaz.dat");
        DatabazaZakaznikov databaza = DatabazaZakaznikov.loadFromFile("zakaznici.dat");
        Zakaznik prihlaseny = null;
        Random rand = new Random();

        System.out.println("Vitajte v požičovni vozidiel!");

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Prihlásiť sa");
            System.out.println("2 - Registrovať nového zákazníka");
            System.out.println("3 - Vypísať všetky vozidlá");
            System.out.println("4 - Vypísať dostupné vozidlá");
            System.out.println("5 - Zobraziť detaily vozidla");
            System.out.println("6 - Prenajať vozidlo");
            System.out.println("7 - Vrátiť vozidlo");
            System.out.println("8 - Vypísať všetkých zákazníkov");
            System.out.println("9 - Odstrániť zákazníka");
            System.out.println("0 - Ukončiť program");

            System.out.print("Vyberte možnosť: ");
            String volba = sc.nextLine();

            switch (volba) {
                case "1": // Prihlásenie
                    int rc = readInt("Zadajte rodné číslo: ");
                    prihlaseny = null;
                    for (int i = 0; i < databaza.getPocetZakaznikov(); i++) {
                        Zakaznik z = databaza.getZakaznik(i);
                        if (z.getRodneCislo() == rc) {
                            prihlaseny = z;
                            break;
                        }
                    }
                    System.out.println(prihlaseny != null ? "Ahoj " + prihlaseny.getMeno() + "!"
                            : "Zákazník s týmto rodným číslom neexistuje.");
                    break;

                case "2": // Registrácia
                    System.out.print("Meno: ");
                    String meno = sc.nextLine();
                    System.out.print("Priezvisko: ");
                    String priezvisko = sc.nextLine();
                    int rodneCislo = readInt("Rodné číslo: ");
                    databaza.registraciaZakaznika(meno, priezvisko, rodneCislo);
                    break;

                case "3": // Výpis všetkých vozidiel
                    garaz.vypisVsetkyVehicleSIndexom();
                    break;

                case "4": // Výpis dostupných
                    garaz.vypisVolneVehicleSIndexom();
                    break;

                case "5": // Detail vozidla
                    int indexDetail = readInt("Zadajte index vozidla: ");
                    garaz.vypisKonkretneVehicle(indexDetail);
                    break;

                case "6": // Prenájom
                    if (prihlaseny == null) {
                        System.out.println("Najprv sa prihláste!");
                        break;
                    }
                    int indexPrenajom = readInt("Zadajte index vozidla na prenájom: ");
                    int dni = readInt("Na koľko dní chcete prenajať vozidlo? ");
                    Vehicle vozidlo = garaz.getVehicle(indexPrenajom);
                    if (vozidlo == null || !vozidlo.getDostupnost()) {
                        System.out.println("Vozidlo nie je dostupné.");
                        break;
                    }
                    garaz.prenajatieVehicle(indexPrenajom, prihlaseny);
                    prihlaseny.setPozicaneVozidloIndex(indexPrenajom);
                    garaz.zaplateniePrenajmu(dni, vozidlo);

                    if (rand.nextInt(100) < 10) {
                        System.out.println("Pri vrátení sa vozidlo poškodilo! Musíte zaplatiť pokutu 50 EUR.");
                    }
                    System.out.println("Vozidlo úspešne prenajaté.");
                    break;

                case "7": // Vrátenie
                    if (prihlaseny == null) {
                        System.out.println("Najprv sa prihláste!");
                        break;
                    }
                    int indexVratenie = prihlaseny.getPozicaneVozidloIndex();
                    if (indexVratenie == -1 || prihlaseny.getPozicaneVozidlo() == null) {
                        System.out.println("Momentálne nemáte žiadne prenajaté vozidlo.");
                        break;
                    }
                    garaz.vratenieVehicle(indexVratenie, prihlaseny);
                    System.out.println("Vozidlo úspešne vrátené.");
                    prihlaseny.setPozicaneVozidloIndex(-1);
                    break;

                case "8": // Zákazníci
                    databaza.vypisovanieZoznamu();
                    break;

                case "9": // Odstránenie zákazníka
                    int rcOdstranit = readInt("Zadajte rodné číslo zákazníka na odstránenie: ");
                    databaza.odstranZakaznikaPodlaRodnehoCisla(rcOdstranit, garaz);
                    break;

                case "0": // Ukončenie
                    System.out.println("Ukončenie programu...");
                    garaz.saveToFile("garaz.dat");
                    databaza.saveToFile("zakaznici.dat");
                    return;

                default:
                    System.out.println("Neplatná voľba!");
            }
        }
    }

    /**
     * Bezpečne načíta celé číslo zo vstupu.
     * Ak používateľ nezadá číslo, pýta sa znova.
     */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Neplatný vstup! Zadajte celé číslo.");
            }
        }
    }
}
