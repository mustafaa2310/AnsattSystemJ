import java.util.List;
import java.util.Scanner;

/**
 * Denne klassen har ansvaret for brukerinteraksjon (menyen).
 * Den vet ingenting om hvordan filen leses eller hvordan
 * lønn beregnes - den bare viser data den får inn.
 * Dette gir lav kobling mellom klassene.
 */
public class Meny {

    private List<Ansatt> ansatte;
    private Scanner scanner;

    public Meny(List<Ansatt> ansatte) {
        this.ansatte = ansatte;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean kjorer = true;

        while (kjorer) {
            skrivMenyValg();
            String valg = scanner.nextLine().trim();

            switch (valg) {
                case "1":
                    visAlleAnsatte();
                    break;
                case "2":
                    visAntallAnsatte();
                    break;
                case "3":
                    visHoyestLonnet();
                    break;
                case "4":
                    kjorer = false;
                    System.out.println("Avslutter programmet. Ha en fin dag!");
                    break;
                default:
                    System.out.println("Ugyldig valg, prøv igjen.");
            }
        }
        scanner.close();
    }

    private void skrivMenyValg() {
        System.out.println("\n===== ANSATT-SYSTEM =====");
        System.out.println("1. Vis alle ansatte");
        System.out.println("2. Vis antall ansatte");
        System.out.println("3. Vis ansatt med høyest lønn");
        System.out.println("4. Avslutt");
        System.out.print("Velg et alternativ: ");
    }

    private void visAlleAnsatte() {
        System.out.println("\n--- Alle ansatte ---");
        for (Ansatt a : ansatte) {
            // Polymorfi i praksis: riktig skrivRapport() kalles automatisk
            // avhengig av om objektet er en Leder eller Utvikler.
            System.out.println(a.skrivRapport());
        }
    }

    private void visAntallAnsatte() {
        System.out.println("Antall registrerte ansatte: " + ansatte.size());
    }

    private void visHoyestLonnet() {
        if (ansatte.isEmpty()) {
            System.out.println("Ingen ansatte registrert.");
            return;
        }

        Ansatt hoyest = ansatte.get(0);
        for (Ansatt a : ansatte) {
            if (a.beregnLonn() > hoyest.beregnLonn()) {
                hoyest = a;
            }
        }
        System.out.println("Høyest lønnet: " + hoyest.skrivRapport());
    }
}
