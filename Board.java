public class Board {
    Piece[][] pieces;
    int moveNumber;
    String turn;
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
        if(pos.getRow()>=0 && pos.getRow()<=8 && pos.getCol()>=0 && pos.getCol()<=8) return true;
        return false;
    }
}
