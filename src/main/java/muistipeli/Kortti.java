package muistipeli;

/**
 * Yksi muistipelin kortti.
 *
 * <p>
 * Kortilla on merkki, esimerkiksi {@code "A"}, ja tieto siitä, onko kuvapuoli
 * ylöspäin. Kortti ei tunne lautaa eikä vuoroja. Säännöt ovat {@link Lauta}-luokassa.
 */
public class Kortti {

    private final String merkki;
    private boolean kuvapuoliYlos;

    /**
     * Luo kortin kuvapuoli alaspäin.
     *
     * @param merkki näkyvä merkki, kun kortti on kuvapuoli ylöspäin
     * @throws IllegalArgumentException jos {@code merkki} on {@code null} tai tyhjä
     */
    public Kortti(String merkki) {
        // TODO: jos merkki on null tai merkki.isBlank(), heitä
        // new IllegalArgumentException("Symboli puuttuu.");
        // Tallenna merkki kenttään this.merkki.
        // Älä käännä korttia: kuvapuoliYlos jää false.
        this.merkki = merkki;
    }

    /**
     * Palauttaa kortin merkin.
     *
     * @return konstruktorissa annettu merkki
     */
    public String haeMerkki() {
        // TODO: palauta kenttä merkki.
        return null;
    }

    /**
     * Kertoo, onko kuvapuoli ylöspäin.
     *
     * @return {@code true} jos kuvapuoli on ylöspäin
     */
    public boolean onkoKuvapuoliYlos() {
        // TODO: palauta kenttä kuvapuoliYlos.
        return false;
    }

    /**
     * Kääntää kortin kuvapuoli ylöspäin. Toinen kutsu ei muuta korttia.
     */
    public void kaannaYlos() {
        // TODO: aseta kuvapuoliYlos = true.
    }

    /**
     * Kääntää kortin kuvapuoli alaspäin. Toinen kutsu ei muuta korttia.
     */
    public void kaannaAlas() {
        // TODO: aseta kuvapuoliYlos = false.
    }
}
