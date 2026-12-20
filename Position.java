// A class to represent a position on the chess board, defined by its row and column indices.

public class Position {
    private final int row;
    private final int col;
    private boolean occupied;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
        this.occupied=false;
    }

    // Getter method for position row
    public int getRow() {
        return this.row;
    }

    // Getter method for position column
    public int getCol() {
        return this.col;
    }
    public boolean getOccupied(){
        return this.occupied;
    }
    public void setOccupied(boolean newValue){
        if(newValue) this.occupied=!newValue;
        else this.occupied=newValue;
    }
}
