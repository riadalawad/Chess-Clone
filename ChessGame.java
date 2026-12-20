// The main class that represents a chess game: the board, its pieces, and the game state.

public class ChessGame {
    // Chess board is 8x8 (0-7 for both rows and columns)
    private final int SIZE = 8;
    private final int BLACK_START = 0;
    private final int WHITE_START = this.SIZE - 1;

    // 2D array for the chess board (null represents an empty square)
    private final Piece[][] board = new Piece[this.SIZE][this.SIZE];

    // Constructor for a new chess board, initialising the board with all pieces in
    // their starting positions
    public ChessGame() {
        for (boolean isWhite : new boolean[] { false, true }) {
            // Determine the starting rows for pawns and back row pieces
            int backRow = isWhite ? this.WHITE_START : this.BLACK_START;
            int pawnRow = isWhite ? this.WHITE_START - 1 : this.BLACK_START + 1;

            // Create pawns on the second row for each color
            for (int col = 0; col < this.SIZE; col++) {
                Position pos = new Position(pawnRow, col);
                this.board[pawnRow][col] = new Pawn(pos, isWhite);
            }

            // Create the back row pieces for each color
            // (Re-enable after implementing other piece classes)

            // this.board[backRow][0] = new Rook(new Position(backRow, 0), isWhite);
            // this.board[backRow][1] = new Knight(new Position(backRow, 1), isWhite);
            // this.board[backRow][2] = new Bishop(new Position(backRow, 2), isWhite);
            // this.board[backRow][3] = new Queen(new Position(backRow, 3), isWhite);
            // this.board[backRow][4] = new King(new Position(backRow, 4), isWhite);
            // this.board[backRow][5] = new Bishop(new Position(backRow, 5), isWhite);
            // this.board[backRow][6] = new Knight(new Position(backRow, 6), isWhite);
            // this.board[backRow][7] = new Rook(new Position(backRow, 7), isWhite);
        }
    }

    public static void main(String[] args) {
        ChessGame game = new ChessGame();
        game.displayBoard();
    }

    // Method to print out the chess board into the terminal
    public void displayBoard() {
        for (int row = 0; row < this.SIZE; row++) {
            for (int col = 0; col < this.SIZE; col++) {
                Piece piece = this.board[row][col];

                if (piece == null) {
                    System.out.print(". ");
                } else {
                    System.out.print(piece.getFormattedSymbol() + " ");
                }
            }

            System.out.println();
        }
    }

    // Method to return peice location
    public Piece getPieceAt(int row, int col)
    {
        return this.board[row][col];
    }

    public boolean isMovePatternValid(Piece piece, Position end)
    {
        return piece.isMoveValid(this.board, end);
    }

    // Moves a piece from its starting position to its destination
    public void movePiece(Position start, Position end)
    {
        int startRow = start.getRow();
        int startCol = start.getCol();

        int endRow = end.getRow();
        int endCol = end.getCol();

        Piece piece = this.board[startRow][startCol];

        // Remove the piece from its starting square
        this.board[startRow][startCol] = null;

        // Place the piece on its destination square
        this.board[endRow][endCol] = piece;

        // Update the piece's own stored position
        piece.setPosition(end);
    }

}
