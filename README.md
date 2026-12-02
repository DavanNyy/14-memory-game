# Soveltava tehtävä: "Muistipeli"

Laudalla on kortteja kuvapuoli alaspäin. Jokaisella kortilla on pari: sama kirjain esiintyy laudalla kahdesti. Pelaaja kääntää vuorossa kaksi korttia. Jos kirjaimet ovat samat, kortit jäävät näkyviin. Jos eivät, ne kääntyvät takaisin. Peli päättyy, kun kaikki parit on löydetty, ja ohjelma kertoo, montako vuoroa siihen kului.

Pelin säännöt ovat luokassa [Board](./src/main/java/memory/Board.java). Yksittäinen kortti on luokassa [Card](./src/main/java/memory/Card.java). Pääohjelma [Main](./src/main/java/memory/Main.java) vain kysyy rivin ja sarakkeen ja tulostaa laudan. Siksi sääntöjä voi testata ilman konsolia.

Esimerkki on 4×4-lauta, kahdeksan paria kirjaimilla A–H. Alla olevat ruudut syntyvät, kun lauta luodaan siemenellä `7`. Alussa kaikki kortit ovat kiinni. `render` palauttaa juuri tämän tekstin, myös viimeisen rivinvaihdon:

```
  0 1 2 3
0 # # # #
1 # # # #
2 # # # #
3 # # # #
```

Pelaaja kääntää ensin kohdan (rivi 0, sarake 2). Siinä on A:

```
  0 1 2 3
0 # # A #
1 # # # #
2 # # # #
3 # # # #
```

Sitten hän kääntää kohdan (0, 0). Siinä on B. Kirjaimet eivät täsmää, joten ruutu näyttää hetken molemmat kortit:

```
  0 1 2 3
0 B # A #
1 # # # #
2 # # # #
3 # # # #
```

Vuoron päätyttyä kortit kääntyvät takaisin. Seuraavalla vuorolla pelaaja kääntää A:n kohdat (0, 2) ja (1, 1). Pari jää auki:

```
  0 1 2 3
0 # # A #
1 # A # #
2 # # # #
3 # # # #
```

Kun kaikki parit on löydetty, sama lauta näyttää tältä. Täydellisessä pelissä vuoroja on 8, yksi jokaista paria kohti. Yllä oleva huti kasvattaa määrää yhdellä.

```
  0 1 2 3
0 B G A D
1 B A D E
2 C E G C
3 F H H F
```

Siemenellä 7 piilotetut kirjaimet ovat siis:

```
B G A D
B A D E
C E G C
F H H F
```

## Tehtävän aloittaminen

Forkkaa ensin tämä repositorio omaan GitHub-repositorioosi GitHubin **Fork**-painikkeella ja kloonaa vasta sitten oma forkkisi koneellesi:

```sh
git clone https://github.com/<oma-github-tunnuksesi>/14-memory-game.git
```

Avaa kloonattu projekti koodieditorissasi. Tarvitset Javan version 21. Pelin saat ajoon koodieditorissasi tai komennolla `./gradlew run` (Windowsissa `.\gradlew.bat run`). Aja komento projektin juuresta.

Saman laudan voi pelata uudestaan antamalla siemenen. Siemen `7` on yllä olevan esimerkin lauta:

```sh
./gradlew run --args="7"          # unix
.\gradlew.bat run --args="7"      # windows
```

Ohjelma kysyy kahta kokonaislukua, riviä ja saraketta. Indeksit alkavat nollasta. Virheellinen rivi kysytään uudestaan, eikä se kuluta vuoroa. Jos ensimmäinen kortti kelpasi ja toinen ei, ensimmäinen jää auki ja ohjelma kysyy vain toista korttia uudelleen.

## Testaaminen

Tehtävän osille on valmiit [JUnit](https://junit.org/)-yksikkötestit hakemistossa [src/test/java](./src/test/java/). Kunkin osan kohdalla kerrotaan, millä testiluokalla se arvioidaan. Voit ajaa testit koodieditorisi testaustyökalulla ([VS Code](https://code.visualstudio.com/docs/java/java-testing), [Eclipse](https://www.vogella.com/tutorials/JUnitEclipse/article.html)) tai [Gradlella](https://docs.gradle.org/current/userguide/java_testing.html), esimerkiksi:

```
./gradlew test --tests BoardSetupTest       # unix
.\gradlew.bat test --tests BoardSetupTest   # windows
```

Lisää komennon loppuun `--info`, jos haluat tarkemmat tiedot epäonnistuneista testeistä. Testien tekniseen toteutukseen ei tarvitse perehtyä. Saat kirjoittaa omia testejä lisää, mutta älä muuta tai poista valmiita testejä.

Älä muuta valmiiden luokkien, metodien ja konstruktorien nimiä, parametreja tai paluuarvojen tyyppejä, sillä silloin testit eivät käänny. Saat tiedoston alkuperäisen version takaisin komennolla `git restore <tiedoston polku>` tai kurssijärjestelmän **Palauta lähtökoodi** -toiminnolla.

Saat lisätä yksityisiä apumetodeja ja yksityisiä apuluokkia. Älä siirrä sääntöjä pääohjelmaan: testit kutsuvat `Card`- ja `Board`-luokkia suoraan.

## Palauttaminen ja pisteet

Jokaisella tehtävän osalla on kurssijärjestelmässä (https://jtjuslin.kapsi.fi/java) oma sivunsa, jonka koodikentissä on osan koodipohja. Kopioi ratkaisusi koodikenttiin tai kirjoita se suoraan niihin. **Testaa ilman palautusta** ajaa osan testit tallentamatta pisteitä, ja **Lähetä** palauttaa ratkaisun. Jokainen testiluokka hyväksytään vain, jos sen kaikki testit menevät läpi, ja pisteet jaetaan hyväksyttyjen testiluokkien mukaan.

**Pisteet kahdessa vaiheessa**

1. Kun ratkaisusi menee läpi kurssijärjestelmässä, saat osasta **puolet pisteistä**.
2. Pushaa lopuksi kaikki julkiseen GitHub-repositorioosi. Paina tämän jälkeen osan sivulla **Lähetä tarkistettavaksi** -nappia. Kun testit menevät läpi, saat osasta **täydet pisteet**. Repositorio saa jäädä julkiseksi.

GitHubissa ei ole arvioivaa YAML-tehtävävirtaa (GitHub Actions -workflowta), eikä `git push` käynnistä arviointia. Kun painat **Lähetä tarkistettavaksi**, kurssijärjestelmän botti hakee koodisi repositoriostasi ja tarkistaa sen samoilla testeillä. Molemmat vaiheet pitää tehdä ennen luvun määräaikaa. Voit lähettää ratkaisusi niin monta kertaa kuin tarvitset, ja voimaan jää paras tulos.


## Miten vuoro etenee

Yksi vuoro on kahden kortin kääntäminen. Laskuri kasvaa vasta, kun vuoro päätetään, oli tulos pari tai huti.

1. `turnUp(rivi, sarake)` kääntää ensimmäisen kuvapuoli alaspäin olevan kortin.
2. `turnUp(rivi, sarake)` kääntää toisen kortin.
3. `isMatch()` on nyt `true`, jos symboleissa on sama kirjain, ja muuten `false`.
4. `completeTurn()` päättää vuoron. Pari jää auki. Huti kääntää molemmat kortit takaisin. Laskuri kasvaa yhdellä, ja `isMatch()` on sen jälkeen taas `false`.
5. `isGameOver()` on `true`, kun jokainen kortti on kuvapuoli ylöspäin eikä vuoro ole kesken. Viimeisen parin kääntäminen ei siis vielä päätä peliä: vuoro pitää päättää.

`Card` ei tarkista näitä sääntöjä. Sen `turnUp` ja `turnDown` vain vaihtavat kortin oman tilan. `Board` päättää, saako kortin kääntää.

Virheellinen siirto heittää poikkeuksen eikä muuta laskuria. `turnUp` tarkistaa asiat tässä järjestyksessä:

1. Jos rivi tai sarake on laudan ulkopuolella, heitä `IllegalArgumentException`.
2. Jos kortti on jo kuvapuoli ylöspäin, heitä `IllegalArgumentException`. Tämä koskee sekä juuri käännettyä korttia että aiemmin löydettyä paria. Samojen koordinaattien syöttäminen kahdesti jää siis tähän kohtaan.
3. Jos kaksi korttia odottaa jo vuoron päättämistä, heitä `IllegalStateException`. Kolmatta korttia ei saa kääntää ennen `completeTurn`-kutsua.

`completeTurn` heittää `IllegalStateException`, jos kortteja ei ole käännetty kahta. `isMatch` ei heitä poikkeusta: se palauttaa `false`, jos kahta korttia ei ole auki.

Poikkeuksen viestin saa kirjoittaa itse. Pääohjelma tulostaa viestin pelaajalle, joten kirjoita se suomeksi. Testit tarkistavat poikkeuksen tyypin, eivät viestin sanaa.


## Laudan piirtäminen

`render` palauttaa merkkijonon eikä tulosta mitään. Ruutu on merkki `#`, kun kortti on kiinni, ja kortin symboli, kun se on auki. Vakio `Board.FACE_DOWN` on tämä merkki.

Ensimmäisellä rivillä on kaksi välilyöntiä ja sarakkeiden indeksit yhdellä välilyönnillä erotettuna. Jokainen seuraava rivi alkaa rivin indeksillä, sitten välilyönti ja ruudut välilyönnillä erotettuna. Jokainen rivi päättyy rivinvaihtoon, myös viimeinen. Indeksit alkavat nollasta.

2×2-lauta kiinni:

```
  0 1
0 # #
1 # #
```

Kun alarivin vasen kortti on auki ja sen symboli on A:

```
  0 1
0 # #
1 A #
```

Rivejä ja sarakkeita on enintään 9, jotta jokainen indeksi on yksi merkki ja sarakkeet pysyvät kohdakkain. Symbolit ovat kirjaimet A–Z, joten pareja on enintään 26.


## Sekoitus

Konstruktori luo parit ennen sekoitusta tässä järjestyksessä: kaksi A-korttia, kaksi B-korttia, kaksi C-korttia ja niin edelleen. 2×2-laudalla lista on siis `A, A, B, B`. 4×4-laudalla se jatkuu kirjaimeen H.

Sekoita lista Fisher–Yates-algoritmilla. Käy indeksi `i` arvosta `koko - 1` alaspäin lukuun 1. Arvo `j` väliltä `0 .. i` kutsulla `random.nextInt(i + 1)` ja vaihda kohdat `i` ja `j` keskenään. Kun `i` on 1, jäljellä on enää kohta 0, eikä sitä tarvitse käydä erikseen. Älä kutsu `nextInt(0)`: se heittää poikkeuksen.

Kirjoita silmukka itse metodiin `shuffle`. Sama `java.util.Random`-siemen tuottaa aina saman listan, koska `Random` on deterministinen. Testit luovat generaattorin kutsulla `new Random(siemen)`.

**Esimerkki.** Lista on `A, B, C, D` ja siemen on 1. `Random` antaa nämä arvot:

1. `i = 3`, `nextInt(4)` on 2. Vaihda kohdat 3 ja 2. Lista on `A, B, D, C`.
2. `i = 2`, `nextInt(3)` on 1. Vaihda kohdat 2 ja 1. Lista on `A, D, B, C`.
3. `i = 1`, `nextInt(2)` on 0. Vaihda kohdat 1 ja 0. Lista on `D, A, B, C`.

Jos lähtölista on parien lista `A, A, B, B` ja siemen on 1, samat vaihdot tuottavat järjestyksen `B, A, A, B`. Konstruktori asettaa sen 2×2-laudalle riveittäin:

```
B A
A B
```

Siemenellä 7 neljän kortin `A, B, C, D` järjestys on `A, B, D, C`. Huomaa, että kahden saman kirjaimen vaihto ei näy lopputuloksessa, vaikka indeksi vaihtui. Siksi sekoitus pitää tarkistaa myös erilaisilla symboleilla, ei vain valmiista laudasta.


## Osa 1: kortti, lauta ja sekoitus *(soveltava, 40 %)*

Toteuta [Card](./src/main/java/memory/Card.java) ja [Board](./src/main/java/memory/Board.java)-luokasta konstruktori, `shuffle` ja `getCard`. Jätä nimet, parametrit ja paluutyypit ennalleen.

* `Card(String symbol)` tallentaa symbolin ja jättää kortin kuvapuoli alaspäin. Heitä `IllegalArgumentException`, jos symboli on `null` tai tyhjä. Pelkät välilyönnit ovat tyhjä symboli.
* `getSymbol` palauttaa symbolin.
* `isFaceUp` palauttaa `true`, kun kuvapuoli on ylöspäin.
* `turnUp` kääntää kuvapuolen ylös. Toinen kutsu ei muuta korttia.
* `turnDown` kääntää kuvapuolen alas. Toinen kutsu ei muuta korttia.
* `Board(int rows, int columns, Random random)` tarkistaa argumentit, luo parit, sekoittaa ne ja asettaa kortit ruudukkoon. Heitä `IllegalArgumentException`, jos rivejä tai sarakkeita ei ole välillä 1–9, jos `random` on `null`, jos ruutuja on pariton määrä tai jos pareja on yli 26. Paikka `(rivi, sarake)` saa sekoitetun listan indeksin `rivi * columns + sarake`.
* `shuffle(List<Card> cards, Random random)` sekoittaa listan paikallaan yllä kuvatulla silmukalla. Heitä `IllegalArgumentException`, jos lista tai `random` on `null`. Yhden kortin lista ja tyhjä lista jäävät ennalleen.
* `getCard(int row, int column)` palauttaa ruudussa olevan kortin, saman olion joka laudalla on. Heitä `IllegalArgumentException`, jos paikka on ulkopuolella.

Metodit `getRows`, `getColumns` ja `getTurnCount` ovat valmiina. Älä muuta niitä.

Arvioinnissa ajetaan testiluokka [BoardSetupTest](./src/test/java/memory/BoardSetupTest.java). Testit tarkistavat kortin tilan, hylätyt argumentit, parien määrän, siemenen 1 ja 7 sekoituksen sekä sen, että sama siemen rakentaa saman laudan.


## Osa 2: vuorot ja virheelliset siirrot *(soveltava, 40 %)*

Toteuta samaan `Board`-luokkaan vuoron metodit. Muista osan 1 tarkistusjärjestys.

* `turnUp(int row, int column)` kääntää kuvapuoli alaspäin olevan kortin ja liittää sen kesken olevaan vuoroon.
* `isMatch` palauttaa `true` vain, kun vuorossa on tasan kaksi korttia ja niiden symbolit ovat samat.
* `completeTurn` päättää vuoron. Huti kääntää molemmat kortit kiinni, pari jättää ne auki. Kasvata `turnCount` yhdellä ja tyhjennä vuoron kortit. Heitä `IllegalStateException`, jos kortteja ei ole kahta.
* `isGameOver` palauttaa `true`, kun jokainen kortti on kuvapuoli ylöspäin ja vuoro ei ole kesken.

Aiemmin hutina käännetyt kortit saa kääntää uudelleen. Löydettyä paria ei saa. Kaksi osumaa kuluttaa kaksi vuoroa. Yksi huti ja sen jälkeen löydetyt parit kuluttavat yhden vuoron enemmän kuin pareja on.

Arvioinnissa ajetaan testiluokka [GameRulesTest](./src/test/java/memory/GameRulesTest.java). Testit pelaavat 2×2-lautaa, 4×4-esimerkkilautaa ja yhden parin lautaa. Ne tarkistavat myös laudan ulkopuolisen paikan, jo auki olevan kortin, kolmannen kortin ja liian aikaisen `completeTurn`-kutsun.


## Osa 3: laudan tulostus *(soveltava, 20 %)*

Toteuta `render`. Käytä kiinni olevalle kortille merkkiä `FACE_DOWN`. Älä tulosta laudasta `System.out`-virtaan: palauta merkkijono, jonka pääohjelma tulostaa.

Tulostuksen testit kääntävät kortteja `Card.turnUp`-metodilla sen jälkeen, kun `getCard` on palauttanut laudan kortin. Ne eivät pelaa vuoroa `Board.turnUp`-metodilla. Siemenellä 7 luodun laudan ruudut ovat samat kuin tämän ohjeen esimerkeissä.

Arvioinnissa ajetaan testiluokka [BoardRenderTest](./src/test/java/memory/BoardRenderTest.java).

Pääohjelmaa ei tarvitse muuttaa. Se kutsuu `render`, `turnUp`, `isMatch`, `completeTurn`, `getTurnCount` ja `isGameOver`. Kun osat 1–3 toimivat, `./gradlew run --args="7"` pelaa tämän ohjeen laudalla.


## Lisenssi ja tekijät

Tämän tehtävän on laatinut Jukka Juslin kurssin aiempien tehtävärepositorioiden rakenteen pohjalta, ja se on lisensoitu [Creative Commons BY-NC-SA -lisenssillä](https://creativecommons.org/licenses/by-nc-sa/4.0/).
