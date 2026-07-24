/**
 * Egendefinert unntaksklasse (custom exception).
 * Kastes når en linje i datafilen ikke er på riktig format.
 * Viser at vi bruker skikkelig unntakshåndtering, ikke bare
 * antar at filen alltid er korrekt.
 */
public class UgyldigDataException extends Exception {
    public UgyldigDataException(String melding) {
        super(melding);
    }
}
