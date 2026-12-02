package muistipeli;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Muistipelin lauta ja säännöt.
 *
 * <p>
 * Konstruktori luo korttiparit, sekoittaa ne ja asettaa ne ruudukkoon.
 * Pelaaja kääntää {@link #kaannaYlos}-metodilla enintään kaksi kuvapuoli
 * alaspäin olevaa korttia. {@link #onPari} kertoo, onko käännetty pari sama.
 * {@link #paataVuoro} jättää parin auki tai kääntää kortit takaisin ja kasvattaa
 * vuorolaskuria. {@link #piirra} palauttaa laudan tekstinä. Sekunnin odotus
 * ei ole tässä luokassa: sen tekee {@link Paaohjelma}.
 */
public class Lauta {

    /**
     * Merkki, jolla kuvapuoli alaspäin oleva kortti piirretään.
     */
    public static final char KUVAPUOLI_ALAS = '#';

    private final int rivit;
    private final int sarakkeet;
    private final Kortti[][] kortit;
    private final List<Sijainti> avoimet = new ArrayList<>();
    private int vuorolaskuri;

    /**
     * Luo laudan ja sekoittaa kortit.
     *
     * <p>
     * Ruutuja on {@code rivit * sarakkeet}. Määrän pitää olla parillinen, koska
     * jokaisella kortilla on pari. Rivejä ja sarakkeita on 1–9, jotta indeksit
     * mahtuvat yhteen merkkiin. Pareja on enintään 26, jotta merkit ovat
     * kirjaimet A–Z.
     *
     * <p>
     * Parit rakennetaan vaiheittain: määrä, merkit, kaksi korttia merkkiä kohti,
     * Fisher–Yates-sekoitus ja sijoitus ruudukkoon.
     *
     * @param rivit rivien määrä, 1–9
     * @param sarakkeet sarakkeiden määrä, 1–9
     * @param satunnainen sekoituksen satunnaislukugeneraattori, ei {@code null}
     * @throws IllegalArgumentException jos mitat eivät kelpaa, ruutuja on
     *                                  pariton määrä, pareja on yli 26 tai
     *                                  {@code satunnainen} on {@code null}
     */
    public Lauta(int rivit, int sarakkeet, Random satunnainen) {
        // TODO: heita IllegalArgumentException, jos rivit tai sarakkeet ei ole
        // valilla 1..9, jos satunnainen on null, jos ruutuja on pariton maara
        // tai jos pareja on yli 26.
        this.rivit = rivit;
        this.sarakkeet = sarakkeet;
        int korkeus = rivit > 0 ? rivit : 0;
        int leveys = sarakkeet > 0 ? sarakkeet : 0;
        this.kortit = new Kortti[korkeus][leveys];

        // Vaihe 1: lasketaan parien maara = rivit*sarakkeet/2
        // TODO: int parienMaara = rivit * sarakkeet / 2;

        // Vaihe 2: valitaan merkit
        // TODO: ensimmainen pari on A, seuraava B, ja niin edelleen.

        // Vaihe 3: lisataan jokainen merkki listaan kahdesti
        // TODO: luo pakka ja lisaa jokaisesta merkista kaksi Kortti-oliota.

        // Vaihe 4: sekoitetaan Fisher-Yates Random(siemen):lla, selitetaan silmukka
        // sekoita kay pakkaa lopusta alkuun. indeksi = koko - 1, koko - 2, ... 1.
        // vaihto = satunnainen.nextInt(indeksi + 1), siis luku valilta 0..indeksi.
        // Kohdat indeksi ja vaihto vaihdetaan. Kun indeksi on 1, silmukka paattyy:
        // viimeinen kortti jaa paikalleen, ja nextInt(0) heittaisi poikkeuksen.
        // TODO: kutsu sekoita(pakka, satunnainen).

        // Vaihe 5: sijoitetaan kortit ruudukkoon
        // TODO: aseta kortit riveittain vasemmalta oikealle, ylimmalta riviltä alkaen.
        // Paikka (rivi, sarake) saa pakasta indeksin rivi * sarakkeet + sarake.
    }

    /**
     * Sekoittaa listan Fisher–Yates-algoritmilla.
     *
     * <p>
     * Sama siemen tuottaa saman järjestyksen, koska {@link Random} on
     * deterministinen.
     *
     * @param kortit sekoitettava lista, ei {@code null}
     * @param satunnainen satunnaislukugeneraattori, ei {@code null}
     * @throws IllegalArgumentException jos {@code kortit} tai {@code satunnainen}
     *                                  on {@code null}
     */
    public static void sekoita(List<Kortti> kortit, Random satunnainen) {
        // TODO: heita IllegalArgumentException, jos kortit tai satunnainen on null.
        // Vaihe 4: sekoitetaan Fisher-Yates Random(siemen):lla, selitetaan silmukka
        // indeksi kay arvosta kortit.size() - 1 alaspain lukuun 1.
        // vaihto arvotaan valilta 0..indeksi kutsulla nextInt(indeksi + 1).
        // Vaihda kohdat indeksi ja vaihto. Silmukka ei kay nollaan asti,
        // koska nextInt(0) heittaisi poikkeuksen.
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
     * Palauttaa tähän mennessä pelattujen vuorojen määrän.
     *
     * <p>
     * Vuoro lasketaan {@link #paataVuoro}-metodissa. Pelin alussa tulos on 0.
     *
     * @return vuorojen määrä
     */
    public int haeVuorot() {
        return vuorolaskuri;
    }

    /**
     * Palauttaa laudalla olevan kortin.
     *
     * <p>
     * Paluuarvo on sama olio, joka on ruudukossa. Kutsujan tekemä
     * {@link Kortti#kaannaYlos} näkyy siis myös laudalla. Peli kääntää kortit
     * {@link #kaannaYlos}-metodilla, joka tarkistaa siirron.
     *
     * @param rivi rivi, alkaen nollasta
     * @param sarake sarake, alkaen nollasta
     * @return ruudun kortti
     * @throws IllegalArgumentException jos rivi tai sarake on laudan ulkopuolella
     */
    public Kortti haeKortti(int rivi, int sarake) {
        // TODO: tarkista rajat ja palauta ruudun kortti.
        return null;
    }

    /**
     * Kääntää yhden kuvapuoli alaspäin olevan kortin kuvapuoli ylöspäin.
     *
     * <p>
     * Kesken olevaan vuoroon kuuluu enintään kaksi korttia. Tarkista tässä
     * järjestyksessä:
     *
     * <ol>
     * <li>Jos rivi tai sarake on laudan ulkopuolella, heitä
     * {@link IllegalArgumentException}.</li>
     * <li>Jos kortti on jo kuvapuoli ylöspäin, heitä
     * {@link IllegalArgumentException}.</li>
     * <li>Jos kaksi korttia odottaa jo {@link #paataVuoro}-kutsua, heitä
     * {@link IllegalStateException}.</li>
     * </ol>
     *
     * Onnistunut kutsu kääntää kortin ja muistaa sen tämän vuoron kortiksi.
     * Metodi ei odota eikä tulosta. {@link Paaohjelma} tulostaa ruudukon ja
     * nukkuu sekunnin, kun molemmat kortit on käännetty.
     *
     * @param rivi rivi, alkaen nollasta
     * @param sarake sarake, alkaen nollasta
     * @throws IllegalArgumentException jos paikka on ulkopuolella tai kortti on
     *                                  jo kuvapuoli ylöspäin
     * @throws IllegalStateException jos vuorossa on jo kaksi korttia
     */
    public void kaannaYlos(int rivi, int sarake) {
        // TODO: tarkista siirto ja kaanna kortti kuvapuoli ylospain.
    }

    /**
     * Kertoo, muodostavatko vuoron kaksi korttia parin.
     *
     * <p>
     * Tulos on {@code true} vain, kun vuorossa on tasan kaksi korttia ja niillä
     * on sama merkki. Muuten tulos on {@code false}, myös pelin alussa ja
     * {@link #paataVuoro}-kutsun jälkeen.
     *
     * @return {@code true} jos auki oleva pari täsmää
     */
    public boolean onPari() {
        // TODO: vertaa vuoron kahden kortin merkkeja.
        return false;
    }

    /**
     * Päättää vuoron.
     *
     * <p>
     * Vuorossa pitää olla tasan kaksi korttia. Jos ne eivät ole pari, käännä
     * molemmat takaisin kuvapuoli alaspäin. Jos ne ovat pari, jätä ne
     * kuvapuoli ylöspäin. Tyhjennä vuoron kortit ja kasvata vuorolaskuria
     * yhdellä. Pari ja huti kuluttavat kumpikin yhden vuoron.
     *
     * @throws IllegalStateException jos kortteja ei ole käännetty kahta
     */
    public void paataVuoro() {
        // TODO: paata vuoro. Huti kaantaa kortit kiinni, pari jattaa ne auki.
        // Kasvata vuorolaskuri yhdella.
    }

    /**
     * Kertoo, onko jokainen pari löydetty.
     *
     * <p>
     * Peli on ohi, kun jokainen kortti on kuvapuoli ylöspäin eikä vuoro ole
     * kesken. Viimeisen parin kääntäminen ei siis vielä päätä peliä: vuoro
     * pitää päättää {@link #paataVuoro}-metodilla.
     *
     * @return {@code true} jos kaikki kortit ovat auki ja vuoro ei ole kesken
     */
    public boolean onPeliOhi() {
        // TODO: palauta true, kun kaikki kortit ovat kuvapuoli ylospain
        // ja avoimet-lista on tyhja.
        return false;
    }

    /**
     * Palauttaa laudan tekstinä.
     *
     * <p>
     * Ensimmäisellä rivillä on kaksi välilyöntiä ja sarakkeiden indeksit
     * välilyönnillä erotettuna. Jokainen seuraava rivi alkaa rivin indeksillä.
     * Sen jälkeen tulevat ruudut välilyönnillä erotettuna. Kuvapuoli alaspäin
     * on {@link #KUVAPUOLI_ALAS}. Kuvapuoli ylöspäin on kortin merkki. Jokainen
     * rivi päättyy rivinvaihtoon, myös viimeinen.
     *
     * <p>
     * 2×2-lauta, kun kaikki kortit ovat kiinni:
     *
     * <pre>
     *   0 1
     * 0 # #
     * 1 # #
     * </pre>
     *
     * @return laudan teksti
     */
    public String piirra() {
        // TODO: rakenna javadocissa kuvattu teksti. Ala tulosta sita itse.
        return "";
    }

    /**
     * Yhden auki olevan kortin paikka. Luokka on laudan yksityinen apu.
     */
    private static final class Sijainti {
        private final int rivi;
        private final int sarake;

        private Sijainti(int rivi, int sarake) {
            this.rivi = rivi;
            this.sarake = sarake;
        }
    }
}
