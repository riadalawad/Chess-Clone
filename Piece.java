public abstract class Piece {
    public String symbol;
    public boolean isWhite;

    private int row;
    private int col;

    // Constructor for a new chess piece
    public Piece(String symbol, int row, int col, boolean isWhite) {
        this.symbol = symbol;
        this.row = row;
        this.col = col;
        this.isWhite = isWhite;
    }

}
