/**
 * Utvikler arver fra Ansatt og legger til programmeringsspråk
 * samt et tillegg per år med erfaring.
 * Egen implementasjon av beregnLonn() -> polymorfi.
 */
public class Utvikler extends Ansatt {

    private String programmeringssprak;
    private int arsErfaring;

    private static final double TILLEGG_PER_AR = 2000.0;

    public Utvikler(String navn, double grunnlon, String programmeringssprak, int arsErfaring) {
        super(navn, grunnlon);
        this.programmeringssprak = programmeringssprak;
        this.arsErfaring = arsErfaring;
    }

    public String getProgrammeringssprak() {
        return programmeringssprak;
    }

    @Override
    public double beregnLonn() {
        return getGrunnlon() + (arsErfaring * TILLEGG_PER_AR);
    }

    @Override
    public String skrivRapport() {
        return super.skrivRapport() + String.format(" | Språk: %s | Erfaring: %d år",
                programmeringssprak, arsErfaring);
    }
}
