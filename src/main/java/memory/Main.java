package memory;

import java.io.PrintStream;
import java.util.Random;
import java.util.Scanner;

/**
 * Kysyy siirrot ja tulostaa laudan. Pelin säännöt ovat luokassa {@link Board}.
 *
 * <p>
 * Ilman argumentteja lauta sekoitetaan uudella satunnaisiemenellä. Argumentti
 * on siemen, jolla saman pelin voi pelata uudestaan:
 * {@code ./gradlew run --args="7"}.
 */
public class Main {

    /**
     * Käynnistää 4×4-muistipelin.
     *
     * @param args valinnainen siemen, esimerkiksi {@code 7}
     */
    public static void main(String[] args) {
        Random random = randomFrom(args);
        if (random == null) {
            return;
        }
        play(new Scanner(System.in), System.out, new Board(4, 4, random));
    }

    /**
     * Pelaa yhden pelin. Metodi päättyy, kun kaikki parit on löydetty tai syöte
     * loppuu.
     *
     * @param scanner rivit, joista siirrot luetaan
     * @param out     tuloste
     * @param board   pelattava lauta
     */
    static void play(Scanner scanner, PrintStream out, Board board) {
        out.println("Muistipeli");
        out.println("Laudalla on pareittain samoja kirjaimia. Käännä vuorossa kaksi korttia.");
        out.println("Anna rivi ja sarake välilyönnillä erotettuna, esimerkiksi 0 1.");
        out.println();
        while (!board.isGameOver()) {
            out.print(board.render());
            out.println();
            if (!turnNext(scanner, out, board, "Ensimmäinen kortti (rivi sarake): ")) {
                return;
            }
            out.print(board.render());
            out.println();
            if (!turnNext(scanner, out, board, "Toinen kortti (rivi sarake): ")) {
                return;
            }
            out.print(board.render());
            if (board.isMatch()) {
                out.println("Pari löytyi!");
            } else {
                out.println("Ei paria, kortit kääntyvät takaisin.");
            }
            board.completeTurn();
            out.println("Vuoroja: " + board.getTurnCount());
            out.println();
        }
        out.print(board.render());
        out.println("Kaikki parit löytyivät " + board.getTurnCount() + " vuorolla.");
    }

    private static Random randomFrom(String[] args) {
        if (args.length == 0) {
            return new Random();
        }
        try {
            long seed = Long.parseLong(args[0]);
            System.out.println("Siemen: " + seed);
            return new Random(seed);
        } catch (NumberFormatException exception) {
            System.out.println("Anna siemen kokonaislukuna, esimerkiksi: ./gradlew run --args=\"7\"");
            return null;
        }
    }

    /**
     * Kysyy yhden kelvollisen kortin. Virheellinen rivi kysytään uudestaan.
     *
     * @return {@code false} jos syöte loppui
     */
    private static boolean turnNext(Scanner scanner, PrintStream out, Board board, String prompt) {
        while (true) {
            out.print(prompt);
            if (!scanner.hasNextLine()) {
                out.println();
                out.println("Syöte loppui.");
                return false;
            }
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                out.println("Anna rivi ja sarake, esimerkiksi 0 1.");
                continue;
            }
            String[] parts = line.split("\\s+");
            if (parts.length != 2) {
                out.println("Anna rivi ja sarake, esimerkiksi 0 1.");
                continue;
            }
            try {
                int row = Integer.parseInt(parts[0]);
                int column = Integer.parseInt(parts[1]);
                board.turnUp(row, column);
                return true;
            } catch (NumberFormatException exception) {
                out.println("Anna rivi ja sarake kokonaislukuina.");
            } catch (IllegalArgumentException | IllegalStateException exception) {
                String message = exception.getMessage();
                out.println(message == null || message.isBlank() ? "Siirto ei kelpaa." : message);
            }
        }
    }
}
