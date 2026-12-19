import java.util.Scanner;

public class ChessBoard
{
    public static void main(String[] args)
    {   
        // Declaring a 2D array for the chess board
        char[][] board = new char[8][8];

        startingBoard(board);
        displayBoard(board);
    }

    // Method to print out the chess board into the terminal
    public static void displayBoard(char[][] board)
    {   
        for (int row = 0; row < 8; row++)
        {
            for (int col = 0; col < 8; col++)
            {
                System.out.print(board[row][col] + " ");
            }

            System.out.println();
        }
    }

    // Starting chess board position
    public static void startingBoard(char[][] board)
    {
        // Ensuring all board locations have '.' to represent an empty sqaure
        for (int row = 0; row < 8; row++)
        {
            for (int col = 0; col < 8; col++)
            {
                board[row][col] = '.';
            }
        }

        // Initialising the black pawns
        for (int col = 0; col < 8; col++)
        {
            board[1][col] = 'p';
        }

        // Initialising the white pawns
        for (int col = 0; col < 8; col++)
        {
            board[6][col] = 'P';
        }

        // Initialising the black back rank units
        board[0][0] = 'r';
        board[0][1] = 'k';
        board[0][2] = 'b';
        board[0][3] = 'q';
        board[0][4] = 'k';
        board[0][5] = 'b';
        board[0][6] = 'k';
        board[0][7] = 'r';

        // Initialising the white back rank units
        board[7][0] = 'R';
        board[7][1] = 'K';
        board[7][2] = 'B';
        board[7][3] = 'Q';
        board[7][4] = 'K';
        board[7][5] = 'B';
        board[7][6] = 'K';
        board[7][7] = 'R';
    }

    // Method to move a piece
    public static void movePiece(char[][] board, int startingRow, int startingCol, int destinationRow, int destinationCol)
    {
        char pieceToMove = board[startingRow][startingCol];

        board[startingRow][startingCol] = '.';

        board[destinationRow][destinationCol] = pieceToMove;

    }

}