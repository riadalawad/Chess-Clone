public class Bishop extends Piece {
    public Bishop(Position pos, boolean isWhite) {
        super("B", pos, isWhite);
    }

    // Piece-specific move validation logic
    @Override
    public boolean isMoveValid(Piece[][] board, Position pos) {
        return false;
    }
}