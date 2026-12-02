package muistipeli;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Muistipelin lauta ja säännöt.
 *
 * <p>
 * Julkinen konstruktori arpoo parien paikat oliolla {@link Random}.
 * Toinen konstruktori asettaa valmiin merkkijonon riveittäin. Sitä käyttävät
 * testit. Sekunnin odotus ei ole tässä luokassa: sen tekee {@link Paaohjelma}.
 */
public class Lauta {

    /**
     * Merkki, jolla kuvapuoli alaspäin oleva kortti piirretään.
     */
    public static final char KUVAPUOLI_ALAS = '#';

    private final int rivit;
    private final int sarakkeet;
    private final Kortti[][] kortit;
    private int aukiOlevia;
    private int ensimmaisenRivi;
    private int ensimmaisenSarake;
    private int toisenRivi;
    private int toisenSarake;
    private int vuorolaskuri;

    /**
     * Luo laudan ja arpoo jokaiselle kortille vapaan paikan.
     *
     * <p>
     * Ruutuja on {@code rivit * sarakkeet}. Määrän pitää olla parillinen.
     * Rivejä ja sarakkeita on 1–9. Pareja on enintään 26, jotta merkit ovat A–Z.
     * Jokainen ajo arpoo paikat uudelleen, koska käytetään {@code new Random()}
     * ilman siementä.
     *
     * @param rivit rivien määrä, 1–9
     * @param sarakkeet sarakkeiden määrä, 1–9
     * @throws IllegalArgumentException jos mitat eivät kelpaa
     */
    public Lauta(int rivit, int sarakkeet) {
        tarkistaKoko(rivit, sarakkeet);
        this.rivit = rivit;
        this.sarakkeet = sarakkeet;
        this.kortit = new Kortti[rivit][sarakkeet];

        // Vaihe 1: lasketaan parien maara = rivit*sarakkeet/2
        // TODO: int parienMaara = rivit * sarakkeet / 2;

        // Vaihe 2: valitaan merkit
        // TODO: merkki 0 on String.valueOf((char) ('A' + 0)), seuraava on 'B'.

        // Vaihe 3: lisataan jokainen merkki listaan kahdesti
        // TODO: List<String> pakka = new ArrayList<>();
        // for-silmukka: pariIndeksi käy luvut 0, 1, ..., parienMaara - 1.
        //   String merkki = String.valueOf((char) ('A' + pariIndeksi));
        //   pakka.add(merkki);
        //   pakka.add(merkki);

        // Vaihe 4: arvotaan vapaa paikka Random-oliolla (new Random() ja nextInt)
        // TODO: List<int[]> vapaat = new ArrayList<>();
        // Käy kaikki rivit ja sarakkeet. Lisää vapaat.add(new int[] { rivi, sarake });
        // Random arpa = new Random();
        // Älä kirjoita sulkuihin lukua. new Random(1) tekisi aina saman laudan.

        // Vaihe 5: sijoitetaan kortit ruudukkoon
        // TODO: for (String merkki : pakka) {
        //     int arvottu = arpa.nextInt(vapaat.size());
        //     int[] paikka = vapaat.remove(arvottu);
        //     kortit[paikka[0]][paikka[1]] = new Kortti(merkki);
        // }
        // nextInt antaa indeksin 0 .. vapaat.size() - 1.
        // remove poistaa paikan, jotta samaan ruutuun ei tule kahta korttia.
    }

    /**
     * Luo laudan valmiilla merkeillä, riveittäin vasemmalta oikealle.
     * Testit käyttävät tätä, jotta ruudut ovat aina samat. Älä muuta tätä.
     *
     * @param rivit rivien määrä, 1–9
     * @param sarakkeet sarakkeiden määrä, 1–9
     * @param merkit ruutujen merkit, pituus {@code rivit * sarakkeet}
     * @throws IllegalArgumentException jos mitat tai taulukko eivät kelpaa
     */
    Lauta(int rivit, int sarakkeet, String[] merkit) {
        tarkistaKoko(rivit, sarakkeet);
        if (merkit == null || merkit.length != rivit * sarakkeet) {
            throw new IllegalArgumentException("Merkkejä pitää olla yhtä monta kuin ruutuja.");
        }
        this.rivit = rivit;
        this.sarakkeet = sarakkeet;
        this.kortit = new Kortti[rivit][sarakkeet];
        int indeksi = 0;
        for (int rivi = 0; rivi < rivit; rivi++) {
            for (int sarake = 0; sarake < sarakkeet; sarake++) {
                kortit[rivi][sarake] = new Kortti(merkit[indeksi]);
                indeksi++;
            }
        }
    }

    /**
     * Palauttaa rivien määrän.
     *
     * @return rivien määrä
     */
    public int haeRivit() {
        return rivit;
    }

    /**
     * Palauttaa sarakkeiden määrän.
     *
     * @return sarakkeiden määrä
     */
    public int haeSarakkeet() {
        return sarakkeet;
    }

    /**
     * Palauttaa pelattujen vuorojen määrän. Pelin alussa tulos on 0.
     *
     * @return vuorojen määrä
     */
    public int haeVuorot() {
        return vuorolaskuri;
    }

    /**
     * Palauttaa laudalla olevan kortin.
     *
     * @param rivi rivi, alkaen nollasta
     * @param sarake sarake, alkaen nollasta
     * @return ruudun kortti
     * @throws IllegalArgumentException jos paikka on laudan ulkopuolella
     */
    public Kortti haeKortti(int rivi, int sarake) {
        tarkistaRajat(rivi, sarake);
        return kortit[rivi][sarake];
    }

    /**
     * Kääntää yhden kiinni olevan kortin auki.
     *
     * <p>
     * Tarkista tässä järjestyksessä: paikka laudalla, kortti ei ole jo auki,
     * ja auki on alle kaksi korttia. Metodi ei odota eikä tulosta.
     *
     * @param rivi rivi, alkaen nollasta
     * @param sarake sarake, alkaen nollasta
     * @throws IllegalArgumentException jos paikka on ulkona tai kortti on jo auki
     * @throws IllegalStateException jos kaksi korttia odottaa jo vuoron päättämistä
     */
    public void kaannaYlos(int rivi, int sarake) {
        // TODO: tee nämä asiat tässä järjestyksessä.
        // 1. Kutsu tarkistaRajat(rivi, sarake).
        // 2. Kortti kortti = kortit[rivi][sarake];
        // 3. Jos kortti.onkoKuvapuoliYlos() on true, heitä
        //    new IllegalArgumentException("Kortti on jo kuvapuoli ylöspäin.");
        // 4. Jos aukiOlevia on jo 2, heitä
        //    new IllegalStateException("Päätä vuoro ennen uuden kortin kääntämistä.");
        // 5. kortti.kaannaYlos();
        // 6. Jos aukiOlevia on 0, tallenna rivi ja sarake kenttiin
        //    ensimmaisenRivi ja ensimmaisenSarake.
        //    Muuten tallenna ne kenttiin toisenRivi ja toisenSarake.
        // 7. Kasvata aukiOlevia yhdellä: aukiOlevia++;
    }

    /**
     * Kertoo, ovatko vuoron kaksi korttia sama merkki.
     *
     * @return {@code true} vain kun auki on tasan kaksi korttia ja merkit täsmäävät
     */
    public boolean onPari() {
        // TODO: jos aukiOlevia ei ole 2, palauta false.
        // Vertaa kortit[ensimmaisenRivi][ensimmaisenSarake].haeMerkki()
        // ja kortit[toisenRivi][toisenSarake].haeMerkki().
        // Palauta true vain, jos merkkijonot ovat samat (equals).
        return false;
    }

    /**
     * Päättää vuoron. Pari jää auki. Huti kääntää molemmat kiinni.
     * Vuorolaskuri kasvaa yhdellä.
     *
     * @throws IllegalStateException jos auki ei ole kahta korttia
     */
    public void paataVuoro() {
        // TODO: jos aukiOlevia ei ole 2, heitä
        // new IllegalStateException("Käännä kaksi korttia ennen vuoron päättämistä.");
        // Jos onPari() on false, kutsu kaannaAlas molemmille korteille:
        // kortit[ensimmaisenRivi][ensimmaisenSarake] ja kortit[toisenRivi][toisenSarake].
        // Jos onPari() on true, älä käännä niitä kiinni.
        // Aseta aukiOlevia = 0 ja kasvata vuorolaskuri yhdellä.
    }

    /**
     * Kertoo, onko jokainen pari löydetty eikä vuoro ole kesken.
     *
     * @return {@code true} jos kaikki kortit ovat auki ja {@code aukiOlevia} on 0
     */
    public boolean onPeliOhi() {
        // TODO: jos aukiOlevia ei ole 0, palauta false.
        // Käy kaikki ruudut. Jos jonkin kortin onkoKuvapuoliYlos() on false, palauta false.
        // Jos jokainen kortti on auki, palauta true.
        return false;
    }

    /**
     * Palauttaa laudan tekstinä. Ei tulosta mitään.
     *
     * <p>
     * Ensimmäinen rivi on kaksi välilyöntiä ja sarakkeiden numerot.
     * Sen jälkeen yksi rivi jokaista lautaa kohti. Kiinni oleva ruutu on
     * {@link #KUVAPUOLI_ALAS}. Jokainen rivi päättyy rivinvaihtoon.
     *
     * @return laudan teksti
     */
    public String piirra() {
        StringBuilder rakentaja = new StringBuilder();
        rakentaja.append("  ");
        for (int sarake = 0; sarake < sarakkeet; sarake++) {
            if (sarake > 0) {
                rakentaja.append(' ');
            }
            rakentaja.append(sarake);
        }
        rakentaja.append('\n');
        for (int rivi = 0; rivi < rivit; rivi++) {
            rakentaja.append(rivi);
            for (int sarake = 0; sarake < sarakkeet; sarake++) {
                rakentaja.append(' ');
                // TODO: jos kortit[rivi][sarake].onkoKuvapuoliYlos() on true,
                // lisää rakentaja.append(kortti.haeMerkki()).
                // Muuten lisää rakentaja.append(KUVAPUOLI_ALAS).
                rakentaja.append(KUVAPUOLI_ALAS);
            }
            rakentaja.append('\n');
        }
        return rakentaja.toString();
    }

    private static void tarkistaKoko(int rivit, int sarakkeet) {
        if (rivit < 1 || rivit > 9 || sarakkeet < 1 || sarakkeet > 9) {
            throw new IllegalArgumentException("Rivien ja sarakkeiden määrän pitää olla välillä 1–9.");
        }
        int ruutuja = rivit * sarakkeet;
        if (ruutuja % 2 != 0) {
            throw new IllegalArgumentException("Kortteja pitää olla parillinen määrä.");
        }
        if (ruutuja / 2 > 26) {
            throw new IllegalArgumentException("Pareja saa olla enintään 26.");
        }
    }

    private void tarkistaRajat(int rivi, int sarake) {
        if (rivi < 0 || rivi >= rivit || sarake < 0 || sarake >= sarakkeet) {
            throw new IllegalArgumentException("Rivi tai sarake on laudan ulkopuolella.");
        }
    }
}
