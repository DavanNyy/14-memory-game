package memory;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Arvioi osan 3: laudan ASCII-tulostuksen. Testiluokka hyväksytään vain, jos
 * sen kaikki testit menevät läpi.
 */
@Timeout(10)
public class BoardRenderTest {

    @Test
    void faceDownTwoByTwoBoard() {
        Board board = new Board(2, 2, new Random(1));
        assertEquals(""
                + "  0 1\n"
                + "0 # #\n"
                + "1 # #\n", board.render());
    }

    @Test
    void faceDownFourByFourBoard() {
        Board board = new Board(4, 4, new Random(7));
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 # # # #\n"
                + "1 # # # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n", board.render());
    }

    @Test
    void faceDownSingleRow() {
        Board board = new Board(1, 2, new Random(5));
        assertEquals(""
                + "  0 1\n"
                + "0 # #\n", board.render());
    }

    @Test
    void oneFaceUpCardReplacesItsHash() {
        Board board = new Board(4, 4, new Random(7));
        board.getCard(0, 2).turnUp();
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 # # A #\n"
                + "1 # # # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n", board.render());
    }

    @Test
    void twoFaceUpCardsMatchTheReadmeFrame() {
        Board board = new Board(4, 4, new Random(7));
        board.getCard(0, 0).turnUp();
        board.getCard(0, 2).turnUp();
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 B # A #\n"
                + "1 # # # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n", board.render());
    }

    @Test
    void matchedPairStaysVisibleInTheRender() {
        Board board = new Board(4, 4, new Random(7));
        board.getCard(0, 2).turnUp();
        board.getCard(1, 1).turnUp();
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 # # A #\n"
                + "1 # A # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n", board.render());
    }

    @Test
    void revealedBoardShowsTheSeed7Layout() {
        Board board = new Board(4, 4, new Random(7));
        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                board.getCard(row, column).turnUp();
            }
        }
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 B G A D\n"
                + "1 B A D E\n"
                + "2 C E G C\n"
                + "3 F H H F\n", board.render());
    }

    @Test
    void renderUsesTheSymbolOfWhateverCardIsFaceUp() {
        Board board = new Board(2, 2, new Random(1));
        board.getCard(1, 0).turnUp();
        String symbol = board.getCard(1, 0).getSymbol();
        assertEquals(""
                + "  0 1\n"
                + "0 # #\n"
                + "1 " + symbol + " #\n", board.render());
    }
}
