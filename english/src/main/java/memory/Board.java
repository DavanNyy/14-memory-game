package memory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The memory-game board and its rules.
 *
 * <p>
 * The public constructor places each pair in a random free cell with
 * {@link Random}. The other constructor lays out a given list of symbols row
 * by row. Tests use that constructor. The one-second wait is not in this
 * class: {@link Main} does it.
 */
public class Board {

    /**
     * The character drawn for a face-down card.
     */
    public static final char FACE_DOWN = '#';

    private final int rows;
    private final int columns;
    private final Card[][] cards;
    private int openCount;
    private int firstRow;
    private int firstColumn;
    private int secondRow;
    private int secondColumn;
    private int turnCount;

    /**
     * Creates a board and picks a free cell for every card.
     *
     * <p>
     * There are {@code rows * columns} cells. The count must be even.
     * Rows and columns are from 1 to 9. There are at most 26 pairs, so the
     * symbols are A–Z. Every run places the cards again, because this uses
     * {@code new Random()} with no seed.
     *
     * @param rows number of rows, 1–9
     * @param columns number of columns, 1–9
     * @throws IllegalArgumentException if the size is not allowed
     */
    public Board(int rows, int columns) {
        checkSize(rows, columns);
        this.rows = rows;
        this.columns = columns;
        this.cards = new Card[rows][columns];

        // Step 1: pair count = rows * columns / 2
        // TODO: int pairCount = rows * columns / 2;

        // Step 2: choose the symbols
        // TODO: symbol 0 is String.valueOf((char) ('A' + 0)), the next one is 'B'.

        // Step 3: add each symbol to the list twice
        // TODO: List<String> deck = new ArrayList<>();
        // for loop: pairIndex visits 0, 1, ..., pairCount - 1.
        //   String symbol = String.valueOf((char) ('A' + pairIndex));
        //   deck.add(symbol);
        //   deck.add(symbol);

        // Step 4: pick a free cell with Random (new Random() and nextInt)
        // TODO: List<int[]> freeCells = new ArrayList<>();
        // Visit every row and column. Add freeCells.add(new int[] { row, column });
        // Random random = new Random();
        // Do not put a number in the parentheses. new Random(1) would always build the same board.

        // Step 5: place the cards on the grid
        // TODO: for (String symbol : deck) {
        //     int picked = random.nextInt(freeCells.size());
        //     int[] cell = freeCells.remove(picked);
        //     cards[cell[0]][cell[1]] = new Card(symbol);
        // }
        // nextInt returns an index from 0 to freeCells.size() - 1.
        // remove takes that cell away so two cards cannot land in the same cell.
    }

    /**
     * Creates a board from the given symbols, row by row from left to right.
     * Tests use this so the cells stay the same. Do not change this.
     *
     * @param rows number of rows, 1–9
     * @param columns number of columns, 1–9
     * @param symbols the cell symbols, length {@code rows * columns}
     * @throws IllegalArgumentException if the size or the array is not allowed
     */
    Board(int rows, int columns, String[] symbols) {
        checkSize(rows, columns);
        if (symbols == null || symbols.length != rows * columns) {
            throw new IllegalArgumentException("There must be as many symbols as cells.");
        }
        this.rows = rows;
        this.columns = columns;
        this.cards = new Card[rows][columns];
        int index = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                cards[row][column] = new Card(symbols[index]);
                index++;
            }
        }
    }

    /**
     * Returns the number of rows.
     *
     * @return the number of rows
     */
    public int getRows() {
        return rows;
    }

    /**
     * Returns the number of columns.
     *
     * @return the number of columns
     */
    public int getColumns() {
        return columns;
    }

    /**
     * Returns how many turns have been played. The result is 0 at the start.
     *
     * @return the turn count
     */
    public int getTurnCount() {
        return turnCount;
    }

    /**
     * Returns the card on the board.
     *
     * @param row the row, starting at zero
     * @param column the column, starting at zero
     * @return the card in that cell
     * @throws IllegalArgumentException if the position is outside the board
     */
    public Card getCard(int row, int column) {
        checkBounds(row, column);
        return cards[row][column];
    }

    /**
     * Turns one face-down card face up.
     *
     * <p>
     * Check in this order: the position is on the board, the card is not
     * already face up, and fewer than two cards are open. This method does
     * not wait and does not print.
     *
     * @param row the row, starting at zero
     * @param column the column, starting at zero
     * @throws IllegalArgumentException if the position is outside or the card is already face up
     * @throws IllegalStateException if two cards are already waiting for the turn to finish
     */
    public void turnUp(int row, int column) {
        // TODO: do these steps in this order.
        // 1. Call checkBounds(row, column).
        // 2. Card card = cards[row][column];
        // 3. If card.isFaceUp() is true, throw
        //    new IllegalArgumentException("The card is already face up.");
        // 4. If openCount is already 2, throw
        //    new IllegalStateException("Finish the turn before turning another card.");
        // 5. card.turnUp();
        // 6. If openCount is 0, store row and column in
        //    firstRow and firstColumn.
        //    Otherwise store them in secondRow and secondColumn.
        // 7. Increase openCount by one: openCount++;
    }

    /**
     * Tells whether the two cards of the turn have the same symbol.
     *
     * @return {@code true} only when exactly two cards are open and the symbols match
     */
    public boolean isMatch() {
        // TODO: if openCount is not 2, return false.
        // Compare cards[firstRow][firstColumn].getSymbol()
        // and cards[secondRow][secondColumn].getSymbol().
        // Return true only when the strings are the same (equals).
        return false;
    }

    /**
     * Finishes the turn. A pair stays face up. A miss turns both cards face down.
     * The turn count grows by one.
     *
     * @throws IllegalStateException if two cards are not open
     */
    public void completeTurn() {
        // TODO: if openCount is not 2, throw
        // new IllegalStateException("Turn two cards before finishing the turn.");
        // If isMatch() is false, call turnDown on both cards:
        // cards[firstRow][firstColumn] and cards[secondRow][secondColumn].
        // If isMatch() is true, do not turn them face down.
        // Set openCount = 0 and increase turnCount by one.
    }

    /**
     * Tells whether every pair has been found and no turn is in progress.
     *
     * @return {@code true} if every card is face up and {@code openCount} is 0
     */
    public boolean isGameOver() {
        // TODO: if openCount is not 0, return false.
        // Visit every cell. If some card's isFaceUp() is false, return false.
        // If every card is face up, return true.
        return false;
    }

    /**
     * Returns the board as text. Does not print anything.
     *
     * <p>
     * The first line is two spaces and the column numbers. Then one line per
     * row. A face-down cell is {@link #FACE_DOWN}. Every line ends with a newline.
     *
     * @return the board text
     */
    public String render() {
        StringBuilder builder = new StringBuilder();
        builder.append("  ");
        for (int column = 0; column < columns; column++) {
            if (column > 0) {
                builder.append(' ');
            }
            builder.append(column);
        }
        builder.append('\n');
        for (int row = 0; row < rows; row++) {
            builder.append(row);
            for (int column = 0; column < columns; column++) {
                builder.append(' ');
                // TODO: if cards[row][column].isFaceUp() is true,
                // append builder.append(card.getSymbol()).
                // Otherwise append builder.append(FACE_DOWN).
                builder.append(FACE_DOWN);
            }
            builder.append('\n');
        }
        return builder.toString();
    }

    private static void checkSize(int rows, int columns) {
        if (rows < 1 || rows > 9 || columns < 1 || columns > 9) {
            throw new IllegalArgumentException("Rows and columns must be between 1 and 9.");
        }
        int cells = rows * columns;
        if (cells % 2 != 0) {
            throw new IllegalArgumentException("The number of cards must be even.");
        }
        if (cells / 2 > 26) {
            throw new IllegalArgumentException("There can be at most 26 pairs.");
        }
    }

    private void checkBounds(int row, int column) {
        if (row < 0 || row >= rows || column < 0 || column >= columns) {
            throw new IllegalArgumentException("Row or column is outside the board.");
        }
    }
}
