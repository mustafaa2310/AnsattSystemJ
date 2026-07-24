/**
 * Abstrakt klasse som representerer en generell ansatt.
 * Alle typer ansatte (Leder, Utvikler) arver fra denne klassen.
 * Klassen demonstrerer innkapsling (private felter + get/set-metoder)
 * og arv/polymorfi via den abstrakte metoden beregnLonn().
 */
public abstract class Ansatt implements Rapporterbar {

    // Private felter -> innkapsling
    private String navn;
    private double grunnlon;

    public Ansatt(String navn, double grunnlon) {
        this.navn = navn;
        this.grunnlon = grunnlon;
    }

    public String getNavn() {
        return navn;
    }

    public double getGrunnlon() {
        return grunnlon;
    }

    /**
     * Abstrakt metode - hver subklasse MÅ implementere sin egen
     * måte å beregne lønn på. Dette er kjernen i polymorfi.
     */
    public abstract double beregnLonn();

    /**
     * Felles rapport-oppførsel som subklassene kan bygge videre på.
     * Implementerer metoden fra Rapporterbar-interfacet.
     */
    @Override
    public String skrivRapport() {
        return String.format("%-25s | Type: %-10s | Lønn: %.2f kr",
                navn, this.getClass().getSimpleName(), beregnLonn());
    }
}
