public class Board {
    Piece[][] pieces;
    int moveNumber;
    String turn;
    final int SIZE=8;
    Board(Piece[][] pieces){
        this.pieces = pieces;
        this.moveNumber=1;
        this.turn="White";
    }
    public void updateTurn(){
        if(this.turn.equals("White")){
            this.turn="Black";
        }
        else{
            this.turn="White";
        }
    }
    public boolean checkInBounds(Position pos){
        if(pos.getRow()>=0 && pos.getRow()<this.SIZE && pos.getCol()>=0 && pos.getCol()<this.SIZE) return true;
        return false;
    }
    public void fillBoard(){
        for(int col=0;col<this.SIZE;col++){
            this.pieces[1][col]=new Pawn(new Position(1,col),true);
            this.pieces[6][col]=new Pawn(new Position(6,col),false);
        }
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
