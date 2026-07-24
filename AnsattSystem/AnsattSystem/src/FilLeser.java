import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Denne klassen har ETT ansvar: lese ansatte fra en tekstfil
 * og lage objekter automatisk (ikke manuell inntasting fra bruker).
 *
 * Forventet linjeformat i filen:
 * LEDER;Navn;Grunnlonn;Bonus;Avdeling
 * UTVIKLER;Navn;Grunnlonn;Sprak;ArsErfaring
 */
public class FilLeser {

    public List<Ansatt> lesAnsatteFraFil(String filnavn) {
        List<Ansatt> ansatte = new ArrayList<>();

        try (BufferedReader leser = new BufferedReader(new FileReader(filnavn))) {
            String linje;
            int linjenummer = 0;

            while ((linje = leser.readLine()) != null) {
                linjenummer++;
                if (linje.isBlank()) {
                    continue;
                }
                try {
                    Ansatt ansatt = parseLinje(linje);
                    ansatte.add(ansatt);
                } catch (UgyldigDataException e) {
                    System.out.println("Advarsel: Hopper over linje " + linjenummer + " -> " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Klarte ikke å lese filen '" + filnavn + "': " + e.getMessage());
        }

        return ansatte;
    }

    /**
     * Tolker en enkelt linje og lager riktig objekttype (Leder/Utvikler).
     * Kaster UgyldigDataException hvis linjen ikke kan tolkes.
     */
    private Ansatt parseLinje(String linje) throws UgyldigDataException {
        String[] deler = linje.split(";");

        if (deler.length < 5) {
            throw new UgyldigDataException("For få felt i linjen: \"" + linje + "\"");
        }

        String type = deler[0].trim().toUpperCase();
        String navn = deler[1].trim();

        try {
            double grunnlon = Double.parseDouble(deler[2].trim());

            switch (type) {
                case "LEDER":
                    double bonus = Double.parseDouble(deler[3].trim());
                    String avdeling = deler[4].trim();
                    return new Leder(navn, grunnlon, bonus, avdeling);

                case "UTVIKLER":
                    String sprak = deler[3].trim();
                    int erfaring = Integer.parseInt(deler[4].trim());
                    return new Utvikler(navn, grunnlon, sprak, erfaring);

                default:
                    throw new UgyldigDataException("Ukjent ansatttype: " + type);
            }
        } catch (NumberFormatException e) {
            throw new UgyldigDataException("Ugyldig tallformat i linjen: \"" + linje + "\"");
        }
    }
}
