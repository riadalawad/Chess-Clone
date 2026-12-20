// A sub-class of Piece that represents a pawn.

public class Pawn extends Piece {
    public Pawn(Position pos, boolean isWhite) {
        super("P", pos, isWhite);
    }

    // Piece-specific move validation logic
    @Override
    public boolean isMoveValid(Piece[][] board, Position pos) {
        return false; // Placeholder for actual pawn move validation logic
    }
}
