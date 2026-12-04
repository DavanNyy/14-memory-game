package memory;

/**
 * One card in the memory game.
 *
 * <p>
 * A card has a symbol, for example {@code "A"}, and knows whether it is face
 * up. A card does not know the board or the turns. The rules are in {@link Board}.
 */
public class Card {

    private final String symbol;
    private boolean faceUp;

    /**
     * Creates a face-down card.
     *
     * @param symbol the symbol shown when the card is face up
     * @throws IllegalArgumentException if {@code symbol} is {@code null} or blank
     */
    public Card(String symbol) {
        // TODO: if symbol is null or symbol.isBlank(), throw
        // new IllegalArgumentException("Symbol is missing.");
        // Store symbol in the field this.symbol.
        // Do not turn the card: faceUp stays false.
        this.symbol = symbol;
    }

    /**
     * Returns the card's symbol.
     *
     * @return the symbol given to the constructor
     */
    public String getSymbol() {
        // TODO: return the field symbol.
        return null;
    }

    /**
     * Tells whether the card is face up.
     *
     * @return {@code true} if the card is face up
     */
    public boolean isFaceUp() {
        // TODO: return the field faceUp.
        return false;
    }

    /**
     * Turns the card face up. A second call does not change the card.
     */
    public void turnUp() {
        // TODO: set faceUp = true.
    }

    /**
     * Turns the card face down. A second call does not change the card.
     */
    public void turnDown() {
        // TODO: set faceUp = false.
    }
}
