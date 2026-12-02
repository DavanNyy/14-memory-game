package muistipeli;

/**
 * Yksi muistipelin kortti.
 *
 * <p>
 * Kortilla on merkki, esimerkiksi {@code "A"}, ja tieto siitä, onko kuvapuoli
 * ylöspäin. Kortti ei tunne lautaa eikä vuoroja: sen voi kääntää, vaikka pelin
 * sääntö ei sitä sallisi. Säännöt ovat {@link Lauta}-luokassa.
 */
public class Kortti {

    private final String merkki;
    private boolean kuvapuoliYlos;

    /**
     * Luo kortin kuvapuoli alaspäin.
     *
     * @param merkki näkyvä merkki, kun kortti on kuvapuoli ylöspäin
     * @throws IllegalArgumentException jos {@code merkki} on {@code null} tai
     *                                  tyhjä, myös pelkkiä välilyöntejä
     */
    public Kortti(String merkki) {
        // TODO: hylkaa null ja tyhja merkki IllegalArgumentExceptionilla.
        // Tallenna merkki. Uusi kortti on kuvapuoli alaspain.
        this.merkki = merkki;
    }

    /**
     * Palauttaa kortin merkin.
     *
     * @return konstruktorissa annettu merkki
     */
    public String haeMerkki() {
        // TODO: palauta merkki.
        return null;
    }

    /**
     * Kertoo, onko kuvapuoli ylöspäin.
     *
     * @return {@code true} jos kuvapuoli on ylöspäin
     */
    public boolean onkoKuvapuoliYlos() {
        // TODO: palauta true, kun kortti on kaannetty kuvapuoli ylospain.
        return false;
    }

    /**
     * Kääntää kortin kuvapuoli ylöspäin. Jos se on jo ylöspäin, kortti ei muutu.
     */
    public void kaannaYlos() {
        // TODO: aseta kuvapuoli ylospain.
    }

    /**
     * Kääntää kortin kuvapuoli alaspäin. Jos se on jo alaspäin, kortti ei muutu.
     */
    public void kaannaAlas() {
        // TODO: aseta kuvapuoli alaspain.
    }
}
