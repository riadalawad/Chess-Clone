import java.util.ArrayList;
import java.util.List;

public class Bishop extends Piece {
    public Bishop(Position pos, boolean isWhite) {
        super("B", pos, isWhite);
    }

    // Piece-specific move validation logic
    @Override
    public boolean isMoveValid(Piece[][] board, Position newPos) {
        return false;
    }

    @Override
    public List<Position> getPseudoLegalMoves(Board board, Position pos) {
        List<Position> pseudoLegalMoves = new ArrayList<>();
        int[] offset = {1, -1};
        for (int i = 0; i < offset.length; i++) {
            for (int j = 0; j < offset.length; j++) {
                int layer = 1;
                Position newPos = new Position(pos.getRow() + offset[i] * layer, pos.getCol() + offset[j] * layer); // get all diagonals
                while(board.checkInBounds(newPos)) {
                    if (board.pieces[newPos.getRow()][newPos.getCol()] == null) {
                        pseudoLegalMoves.add(newPos);
                    } else {
                        Piece piece = board.pieces[newPos.getRow()][newPos.getCol()];
                        if (piece.getIsWhite() == this.getIsWhite()) {
                            // same colour
                            // ignore this piece 
                        } else {
                            // different colour
                            pseudoLegalMoves.add(newPos);
                            //ignore every other preceding piece
                        }
                        break;
                    }
                    layer++;
                    newPos = new Position(pos.getRow() + offset[i] * layer, pos.getCol() + offset[j] * layer);
                }
            }
        }
        return pseudoLegalMoves;
    }
}