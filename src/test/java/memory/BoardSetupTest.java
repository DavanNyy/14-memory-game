package memory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Arvioi osan 1: kortin, laudan luonnin ja Fisher–Yates-sekoituksen.
 * Testiluokka hyväksytään vain, jos sen kaikki testit menevät läpi.
 */
@Timeout(10)
public class BoardSetupTest {

    @Test
    void cardKeepsItsSymbolAndStartsFaceDown() {
        Card card = new Card("A");
        assertEquals("A", card.getSymbol());
        assertFalse(card.isFaceUp());
    }

    @Test
    void cardTurnsUpAndDown() {
        Card card = new Card("B");
        card.turnUp();
        assertTrue(card.isFaceUp());
        assertEquals("B", card.getSymbol());

        card.turnUp();
        assertTrue(card.isFaceUp());

        card.turnDown();
        assertFalse(card.isFaceUp());
        card.turnDown();
        assertFalse(card.isFaceUp());
    }

    @Test
    void cardRejectsAMissingSymbol() {
        assertThrows(IllegalArgumentException.class, () -> new Card(null));
        assertThrows(IllegalArgumentException.class, () -> new Card(""));
        assertThrows(IllegalArgumentException.class, () -> new Card("   "));
    }

    @Test
    void constructorRejectsBadDimensionsAndAMissingRandom() {
        Random random = new Random(1);
        assertThrows(IllegalArgumentException.class, () -> new Board(0, 4, random));
        assertThrows(IllegalArgumentException.class, () -> new Board(4, 0, random));
        assertThrows(IllegalArgumentException.class, () -> new Board(-1, 2, random));
        assertThrows(IllegalArgumentException.class, () -> new Board(2, -1, random));
        assertThrows(IllegalArgumentException.class, () -> new Board(10, 2, random));
        assertThrows(IllegalArgumentException.class, () -> new Board(2, 10, random));
        assertThrows(IllegalArgumentException.class, () -> new Board(3, 3, random));
        assertThrows(IllegalArgumentException.class, () -> new Board(1, 1, random));
        assertThrows(IllegalArgumentException.class, () -> new Board(9, 6, random));
        assertThrows(IllegalArgumentException.class, () -> new Board(2, 2, null));
    }

    @Test
    void newBoardIsFaceDownAndHasEachSymbolTwice() {
        Board board = new Board(4, 4, new Random(7));
        assertEquals(4, board.getRows());
        assertEquals(4, board.getColumns());
        assertEquals(0, board.getTurnCount());

        Map<String, Integer> counts = new HashMap<>();
        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                Card card = board.getCard(row, column);
                assertFalse(card.isFaceUp(), "kortti alkaa kuvapuoli alaspäin");
                counts.merge(card.getSymbol(), 1, Integer::sum);
            }
        }
        assertEquals(8, counts.size());
        for (int pair = 0; pair < 8; pair++) {
            String symbol = String.valueOf((char) ('A' + pair));
            assertEquals(2, counts.get(symbol), symbol);
        }
    }

    @Test
    void pairIsTwoDifferentCards() {
        Board board = new Board(2, 2, new Random(1));
        Card first = board.getCard(0, 1);
        Card second = board.getCard(1, 0);
        assertEquals("A", first.getSymbol());
        assertEquals("A", second.getSymbol());
        assertNotSame(first, second);
    }

    @Test
    void getCardRejectsAPositionOutsideTheBoard() {
        Board board = new Board(2, 2, new Random(1));
        assertThrows(IllegalArgumentException.class, () -> board.getCard(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> board.getCard(0, -1));
        assertThrows(IllegalArgumentException.class, () -> board.getCard(2, 0));
        assertThrows(IllegalArgumentException.class, () -> board.getCard(0, 2));
    }

    @Test
    void shuffleRejectsAMissingListOrRandom() {
        assertThrows(IllegalArgumentException.class, () -> Board.shuffle(null, new Random(1)));
        assertThrows(IllegalArgumentException.class, () -> Board.shuffle(new ArrayList<>(), null));
    }

    @Test
    void shuffleLeavesAShortListUntouched() {
        List<Card> empty = new ArrayList<>();
        Board.shuffle(empty, new Random(1));
        assertEquals(0, empty.size());

        List<Card> one = new ArrayList<>();
        one.add(new Card("A"));
        Board.shuffle(one, new Random(1));
        assertEquals(1, one.size());
        assertEquals("A", one.get(0).getSymbol());
    }

    @Test
    void shuffleWithSeed1SwapsDistinctSymbols() {
        assertEquals(List.of("D", "A", "B", "C"), symbolsAfterShuffle(1));
    }

    @Test
    void shuffleWithSeed7SwapsDistinctSymbols() {
        assertEquals(List.of("A", "B", "D", "C"), symbolsAfterShuffle(7));
    }

    @Test
    void sameSeedShufflesTwoListsTheSameWay() {
        assertEquals(symbolsAfterShuffle(42), symbolsAfterShuffle(42));
        assertEquals(List.of("D", "A", "B", "C"), symbolsAfterShuffle(1));
    }

    @Test
    void seed1PlacesTheTwoByTwoBoardInAKnownOrder() {
        Board board = new Board(2, 2, new Random(1));
        assertEquals(List.of("B", "A", "A", "B"), symbols(board));
    }

    @Test
    void seed7PlacesTheExampleBoardInAKnownOrder() {
        Board board = new Board(4, 4, new Random(7));
        assertEquals(List.of(
                "B", "G", "A", "D",
                "B", "A", "D", "E",
                "C", "E", "G", "C",
                "F", "H", "H", "F"), symbols(board));
    }

    @Test
    void anotherSeedPlacesADifferentKnownBoard() {
        Board board = new Board(4, 4, new Random(42));
        assertEquals(List.of(
                "H", "C", "A", "A",
                "D", "F", "H", "E",
                "B", "C", "E", "G",
                "G", "D", "B", "F"), symbols(board));
    }

    @Test
    void sameSeedBuildsTheSameBoardTwice() {
        assertEquals(symbols(new Board(4, 4, new Random(7))), symbols(new Board(4, 4, new Random(7))));
        assertEquals(symbols(new Board(6, 6, new Random(3))), symbols(new Board(6, 6, new Random(3))));
    }

    private static List<String> symbolsAfterShuffle(long seed) {
        List<Card> cards = new ArrayList<>();
        cards.add(new Card("A"));
        cards.add(new Card("B"));
        cards.add(new Card("C"));
        cards.add(new Card("D"));
        Board.shuffle(cards, new Random(seed));
        List<String> symbols = new ArrayList<>();
        for (Card card : cards) {
            symbols.add(card.getSymbol());
        }
        return symbols;
    }

    private static List<String> symbols(Board board) {
        List<String> symbols = new ArrayList<>();
        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                symbols.add(board.getCard(row, column).getSymbol());
            }
        }
        return symbols;
    }
}
