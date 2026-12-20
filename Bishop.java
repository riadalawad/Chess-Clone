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
        List<Position> pseudoLegalMoves = new ArrayList<>(); // Stores all possible possitions for the bishop without considering if the king will be in check by moving to that position
        int[] offset = {1, -1};
        for (int i = 0; i < offset.length; i++) {
            for (int j = 0; j < offset.length; j++) {
                int count = 1; // Keeps track of how far we are along the diagonal.
                Position newPos = new Position(pos.getRow() + offset[i] * count, pos.getCol() + offset[j] * count); // Create a new position
                while(board.checkInBounds(newPos)) { 

                    Piece piece = board.pieces[newPos.getRow()][newPos.getCol()];
                    
                    if (piece == null) {
                        // If there is no piece at that position, then moving the bishop to that position is legal
                        pseudoLegalMoves.add(newPos);
                    } else {
                        if (piece.getIsWhite() != this.getIsWhite()) {
                            // If there is a piece of the opposite colour at that position, then the position is legal to move to (attacking the piece with the bishop).
                            pseudoLegalMoves.add(newPos);
                        } else {
                            // If there is a piece of the same colour at that position, then do nothing.
                        }
                        break; // Break out of the while loop to stop adding positions along this diagonal because the bishop cannot jump over pieces.
                    }
                    count++;
                    newPos = new Position(pos.getRow() + offset[i] * count, pos.getCol() + offset[j] * count); // Update the position further along the diagonal
                }
            }
        }
        return pseudoLegalMoves;
    }
}