public class GameController
{
    private ChessGame game;
    private boolean whiteTurn;

    public GameController(ChessGame game)
    {
        this.game = game;
        this.whiteTurn = true;
    }

    public boolean attemptMove(int startRow, int startCol, int newRow, int newCol)
    {
        Piece piece = game.getPieceAt(startRow, startCol);

        if (piece == null)
        {
            return false;
        }

    }
}
