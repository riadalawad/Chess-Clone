// A super-class from which all chess pieces are derived.

import java.util.List;

public abstract class Piece {
    private final String symbol;
    private final boolean isWhite;

    private Position pos;

    // Constructor for a new chess piece
    public Piece(String symbol, Position pos, boolean isWhite) {
        this.symbol = symbol;
        this.pos = pos;
        this.isWhite = isWhite;
    }

    // Get the raw symbol
    public String getSymbol() {
        return this.symbol;
    }

    // Get the formatted symbol (Uppercase for white, lowercase for black)
    public String getFormattedSymbol() {
        return this.isWhite ? this.symbol.toUpperCase() : this.symbol.toLowerCase();
    }

    // Get whether the piece is white or black
    public boolean getIsWhite() {
        return this.isWhite;
    }

    // Setter method to update the piece's position
    public void setPosition(Position pos) {
        this.pos = pos;
    }

    // Getter method to retrieve the piece's position
    public Position getPosition() {
        return this.pos;
    }

    // Subclasses will implement this method independently to determine if a move is
    // valid for its piece type
    public abstract boolean isMoveValid(Piece[][] board, Position newPos);

    public abstract List<Position> getPseudoLegalMoves(Piece[][] board, Position pos);
    
}
