// A super-class from which all chess pieces are derived.

public abstract class Piece {
    private final String symbol;
    private final boolean isWhite;

    private int row;
    private int col;

    // Constructor for a new chess piece
    public Piece(String symbol, int row, int col, boolean isWhite) {
        this.symbol = symbol;
        this.row = row;
        this.col = col;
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

    // Getter method to retrieve what row the piece is on
    public static int getRow()
    {
        return this.row;
    }

    // Getter method to retrieve what column the piece is on
    public static int getCol()
    {
        return this.col;
    }

    // Setter method to update the piece's position
    public static setPosition(int row, int col)
    {
        this.row = row;
        this.col = col;
    }

    // Subclasses will implement this method independently to determine if a move is
    // valid for its piece type
    public abstract boolean isMoveValid(Piece[][] board, int newRow, int newCol);

}
