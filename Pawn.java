// A sub-class of Piece that represents a pawn.

public class Pawn extends Piece {
    public Pawn(int row, int col, boolean isWhite) {
        super("P", row, col, isWhite);
    }

    // Piece-specific move validation logic
    @Override
    public boolean isMoveValid(Piece[][] board, int newRow, int newCol) {
        return false; // Placeholder for actual pawn move validation logic
    }
}
