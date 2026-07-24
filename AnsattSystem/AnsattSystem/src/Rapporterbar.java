/**
 * Interface som sikrer at alle klasser som implementerer det
 * kan generere en rapport-tekst. Brukes av Ansatt (og dermed
 * alle subklasser via arv).
 */
public interface Rapporterbar {
    String skrivRapport();
}
