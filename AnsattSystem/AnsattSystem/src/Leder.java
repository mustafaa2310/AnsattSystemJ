/**
 * Leder arver fra Ansatt og legger til et bonusbeløp.
 * Overstyrer (overrider) beregnLonn() -> eksempel på polymorfi.
 */
public class Leder extends Ansatt {

    private double bonus;
    private String avdeling;

    public Leder(String navn, double grunnlon, double bonus, String avdeling) {
        super(navn, grunnlon); // kaller konstruktøren i Ansatt
        this.bonus = bonus;
        this.avdeling = avdeling;
    }

    public String getAvdeling() {
        return avdeling;
    }

    @Override
    public double beregnLonn() {
        return getGrunnlon() + bonus;
    }

    @Override
    public String skrivRapport() {
        // Bygger videre på den generelle rapporten fra Ansatt
        return super.skrivRapport() + String.format(" | Avdeling: %s | Bonus: %.2f kr", avdeling, bonus);
    }
}
