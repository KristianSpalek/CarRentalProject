public class TestUkladania {

    public static void main(String[] args) {
        // Vytvorenie garáže a databázy zákazníkov
        Garaz garaz = new Garaz();
        DatabazaZakaznikov databaza = new DatabazaZakaznikov();

        // Pridanie zákazníkov
        Zakaznik z1 = new Zakaznik("Jozef", "Novak", 123456);
        Zakaznik z2 = new Zakaznik("Marta", "Kovacova", 654321);
        databaza.pridajZakaznika(z1);
        databaza.pridajZakaznika(z2);

        // Prenajatie vozidiel
        garaz.prenajatieVehicle(0, z1); // Tesla Model S
        garaz.prenajatieVehicle(8, z2); // Honda CB500

        // Uloženie do súboru
        garaz.saveToFile("garaz.dat");
        databaza.saveToFile("zakaznici.dat");

        System.out.println("\n=== Úspešne uložené dáta ===\n");

        // Načítanie zo súboru
        Garaz nacitanaGaraz = Garaz.loadFromFile("garaz.dat");
        DatabazaZakaznikov nacitanaDatabaza = DatabazaZakaznikov.loadFromFile("zakaznici.dat");

        // Výpis obsahu pre overenie
        System.out.println("=== Obsah garáže po načítaní ===");
        nacitanaGaraz.vypisVsetkyVehicle();

        System.out.println("\n=== Zoznam zákazníkov po načítaní ===");
        nacitanaDatabaza.vypisovanieZoznamu();

        // Overenie prenajatých vozidiel
        System.out.println("\n=== Prenajaté vozidlá po načítaní ===");
        for (int i = 0; i < nacitanaDatabaza.getPocetZakaznikov(); i++) {
            Zakaznik z = nacitanaDatabaza.getZakaznik(i);
            z.vypisZakaznika();
        }
    }
}
