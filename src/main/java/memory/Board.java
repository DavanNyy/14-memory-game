package memory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Muistipelin lauta ja säännöt.
 *
 * <p>
 * Konstruktori luo korttiparit, sekoittaa ne ja asettaa ne ruudukkoon.
 * Pelaaja kääntää {@link #turnUp}-metodilla enintään kaksi kuvapuoli alaspäin
 * olevaa korttia. {@link #isMatch} kertoo, onko käännetty pari sama.
 * {@link #completeTurn} jättää parin auki tai kääntää kortit takaisin ja
 * kasvattaa vuorolaskuria. {@link #render} palauttaa laudan tekstinä.
 */
public class Board {

    /**
     * Merkki, jolla kuvapuoli alaspäin oleva kortti piirretään.
     */
    public static final char FACE_DOWN = '#';

    private final int rows;
    private final int columns;
    private final Card[][] cards;
    private final List<Position> pending = new ArrayList<>();
    private int turnCount;

    /**
     * Luo laudan ja sekoittaa kortit.
     *
     * <p>
     * Ruutuja on {@code rows * columns}. Määrän pitää olla parillinen, koska
     * jokaisella kortilla on pari. Rivejä ja sarakkeita on 1–9, jotta indeksit
     * mahtuvat yhteen merkkiin. Pareja on enintään 26, jotta symbolit ovat
     * kirjaimet A–Z.
     *
     * <p>
     * Ennen sekoitusta parit luodaan järjestyksessä A, A, B, B, C, C ja niin
     * edelleen. Sekoitus tehdään metodilla {@link #shuffle}. Sen jälkeen kortit
     * asetetaan riveittäin vasemmalta oikealle, ylimmältä riviltä alkaen.
     *
     * @param rows    rivien määrä, 1–9
     * @param columns sarakkeiden määrä, 1–9
     * @param random  sekoituksen satunnaislukugeneraattori, ei {@code null}
     * @throws IllegalArgumentException jos mitat eivät kelpaa, ruutuja on
     *                                  pariton määrä, pareja on yli 26 tai
     *                                  {@code random} on {@code null}
     */
    public Board(int rows, int columns, Random random) {
        // TODO: heitä IllegalArgumentException, jos rows tai columns ei ole
        // välillä 1..9, jos random on null, jos ruutuja on pariton määrä
        // tai jos pareja on yli 26.
        //
        // Luo jokaista paria kohti kaksi Card-oliota. Ensimmäinen pari on A,
        // toinen B, ja niin edelleen. Lisää ne listaan järjestyksessä
        // A, A, B, B, C, C. Sekoita lista shuffle-metodilla.
        // Aseta kortit taulukkoon riveittäin: paikka (rivi, sarake) saa
        // listan indeksin rivi * columns + sarake.
        this.rows = rows;
        this.columns = columns;
        int height = rows > 0 ? rows : 0;
        int width = columns > 0 ? columns : 0;
        this.cards = new Card[height][width];
    }

    /**
     * Sekoittaa listan Fisher–Yates-algoritmilla.
     *
     * <p>
     * Käy indeksi {@code i} arvosta {@code cards.size() - 1} alaspäin lukuun 1.
     * Vaihda kohdat {@code i} ja {@code random.nextInt(i + 1)} keskenään.
     * Silmukka päättyy, kun {@code i} on 1: {@code nextInt(0)} heittäisi
     * poikkeuksen, eikä viimeistä korttia tarvitse vaihtaa itsensä kanssa.
     * Sama siemen tuottaa saman järjestyksen, koska {@link Random} on
     * deterministinen.
     *
     * @param cards  sekoitettava lista, ei {@code null}
     * @param random satunnaislukugeneraattori, ei {@code null}
     * @throws IllegalArgumentException jos {@code cards} tai {@code random} on
     *                                  {@code null}
     */
    public static void shuffle(List<Card> cards, Random random) {
        // TODO: sekoita lista paikallaan Fisher–Yates-algoritmilla.
        // for (int i = cards.size() - 1; i > 0; i--) {
        //     int j = random.nextInt(i + 1);
        //     vaihda cards.get(i) ja cards.get(j)
        // }
    }

    /**
     * Palauttaa rivien määrän.
     *
     * @return rivien määrä
     */
    public int getRows() {
        return rows;
    }

    /**
     * Palauttaa sarakkeiden määrän.
     *
     * @return sarakkeiden määrä
     */
    public int getColumns() {
        return columns;
    }

    /**
     * Palauttaa tähän mennessä pelattujen vuorojen määrän.
     *
     * <p>
     * Vuoro lasketaan {@link #completeTurn}-metodissa. Pelin alussa tulos on 0.
     *
     * @return vuorojen määrä
     */
    public int getTurnCount() {
        return turnCount;
    }

    /**
     * Palauttaa laudalla olevan kortin.
     *
     * <p>
     * Paluuarvo on sama olio, joka on ruudukossa. Kutsujan tekemä
     * {@link Card#turnUp} näkyy siis myös laudalla. Peli kääntää kortit
     * {@link #turnUp}-metodilla, joka tarkistaa siirron.
     *
     * @param row    rivi, alkaen nollasta
     * @param column sarake, alkaen nollasta
     * @return ruudun kortti
     * @throws IllegalArgumentException jos rivi tai sarake on laudan ulkopuolella
     */
    public Card getCard(int row, int column) {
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
     * <li>Jos kaksi korttia odottaa jo {@link #completeTurn}-kutsua, heitä
     * {@link IllegalStateException}.</li>
     * </ol>
     *
     * Onnistunut kutsu kääntää kortin ja muistaa sen tämän vuoron kortiksi.
     *
     * @param row    rivi, alkaen nollasta
     * @param column sarake, alkaen nollasta
     * @throws IllegalArgumentException jos paikka on ulkopuolella tai kortti on
     *                                  jo kuvapuoli ylöspäin
     * @throws IllegalStateException    jos vuorossa on jo kaksi korttia
     */
    public void turnUp(int row, int column) {
        // TODO: tarkista siirto ja käännä kortti kuvapuoli ylöspäin.
    }

    /**
     * Kertoo, muodostavatko vuoron kaksi korttia parin.
     *
     * <p>
     * Tulos on {@code true} vain, kun vuorossa on tasan kaksi korttia ja niillä
     * on sama symboli. Muuten tulos on {@code false}, myös pelin alussa ja
     * {@link #completeTurn}-kutsun jälkeen.
     *
     * @return {@code true} jos auki oleva pari täsmää
     */
    public boolean isMatch() {
        // TODO: vertaa vuoron kahden kortin symboleita.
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
    public void completeTurn() {
        // TODO: päätä vuoro. Huti kääntää kortit kiinni, pari jättää ne auki.
        // Kasvata turnCount yhdellä.
    }

    /**
     * Kertoo, onko jokainen pari löydetty.
     *
     * <p>
     * Peli on ohi, kun jokainen kortti on kuvapuoli ylöspäin eikä vuoro ole
     * kesken. Viimeisen parin kääntäminen ei siis vielä päätä peliä: vuoro
     * pitää päättää {@link #completeTurn}-metodilla.
     *
     * @return {@code true} jos kaikki kortit ovat auki ja vuoro ei ole kesken
     */
    public boolean isGameOver() {
        // TODO: palauta true, kun kaikki kortit ovat kuvapuoli ylöspäin
        // ja pending-lista on tyhjä.
        return false;
    }

    /**
     * Palauttaa laudan tekstinä.
     *
     * <p>
     * Ensimmäisellä rivillä on kaksi välilyöntiä ja sarakkeiden indeksit
     * välilyönnillä erotettuna. Jokainen seuraava rivi alkaa rivin indeksillä.
     * Sen jälkeen tulevat ruudut välilyönnillä erotettuna. Kuvapuoli alaspäin
     * on {@link #FACE_DOWN}. Kuvapuoli ylöspäin on kortin symboli. Jokainen rivi
     * päättyy rivinvaihtoon, myös viimeinen.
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
    public String render() {
        // TODO: rakenna yllä kuvattu teksti. Älä tulosta sitä itse.
        return "";
    }

    /**
     * Yhden auki olevan kortin paikka. Luokka on laudan yksityinen apu.
     */
    private static final class Position {
        private final int row;
        private final int column;

        private Position(int row, int column) {
            this.row = row;
            this.column = column;
        }
    }
}
