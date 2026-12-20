public class GameController
{
    private ChessGame game;
    private boolean whiteTurn;

    public GameController(ChessGame game)
    {
        this.game = game;
        this.whiteTurn = true;
    }

    public boolean attemptMove(Move move)
    {

        Position start = move.getStart();
        Position end = move.getEnd();

        int startRow = start.getRow();
        int startCol = start.getCol();

        int newRow = end.getRow();
        int newCol = end.getCol();

        if ((startRow < 0) || (startRow > 7) || (startCol < 0) || (startCol > 7))
        {
            return false;
        }

        if ((newRow < 0) || (newRow > 7) || (newCol < 0) || (newCol > 7))
        {
            return false;
        }

        Piece piece = game.getPieceAt(startRow, startCol);
        Piece destinationPiece = game.getPieceAt(newRow, newCol);

        if (piece == null)
        {
            return false;
        }

        if (whiteTurn != piece.getIsWhite())
        {
            return false;
        }

        if ((destinationPiece != null) && (piece.getIsWhite() == destinationPiece.getIsWhite()))
        {
            return false;
        }

        if (!game.isMovePatternValid(piece, end))
        {
            return false;
        }

        game.movePiece(start, end);

        whiteTurn = !whiteTurn;

        return true;
    }
}