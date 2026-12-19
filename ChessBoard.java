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

    public static void startingBoard(char[][] board)
    {
        for (int col = 0; col < 8; col++)
        {
            board[1][col] = 'p';
        }

        for (int col = 0; col < 8; col++)
        {
            board[6][col] = 'P';
        }
    }
}





