import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Main-klassen har KUN ansvar for å starte programmet:
 * 1) Be FilLeser lese data fra fil
 * 2) Sende dataene videre til Meny
 * Selve logikken ligger i de andre klassene (god ansvarsfordeling).
 */
public class Main {
    public static void main(String[] args) {
        // Tvinger UTF-8 på output, uavhengig av terminalens standard codepage,
        // slik at æ/ø/å vises riktig (Windows-konsoll bruker ofte Cp1252/850).
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        String filnavn = "ansatte.txt";

        FilLeser filLeser = new FilLeser();
        List<Ansatt> ansatte = filLeser.lesAnsatteFraFil(filnavn);

        System.out.println("Leste inn " + ansatte.size() + " ansatte fra " + filnavn);

        Meny meny = new Meny(ansatte);
        meny.start();
    }
}
