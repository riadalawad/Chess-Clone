public class GameController
{
    private ChessGame game;
    private boolean whiteTurn;

    public GameController(ChessGame game)
    {
        this.game = game;
        this.whiteTurn = true;
    }
}
