import java.util.Scanner;

public class ConnectFour {

    private static final int ROWS = 6;
    private static final int COLUMNS = 7;
    private static final char EMPTY_SLOT = '.';
    private static final char PLAYER_ONE = 'X';
    private static final char PLAYER_TWO = 'O';

    private static char[][] board = new char[ROWS][COLUMNS];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        initBoard();

        boolean gameWon = false;
        char currentPlayer = PLAYER_ONE;

        while (true) {
            printBoard();
            System.out.print("Player " + currentPlayer + " - Choose a column (0-6): ");
            int column;

            try {
                column = scanner.nextInt();
                if (column < 0 || column >= COLUMNS) {
                    System.out.println("Invalid column. Try again.");
                    continue;
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                scanner.next(); // Clear buffer
                continue;
            }

            if (!dropDisc(currentPlayer, column)) {
                System.out.println("Column is full. Try a different one.");
                continue;
            }

            if (checkWin(currentPlayer)) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                break;
            }

            if (isBoardFull()) {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }

            // Switch player
            currentPlayer = (currentPlayer == PLAYER_ONE) ? PLAYER_TWO : PLAYER_ONE;
        }

        scanner.close();
    }

    // Initialize board with empty slots
    public static void initBoard() {
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLUMNS; j++)
                board[i][j] = EMPTY_SLOT;
    }

    // Print the board
    public static void printBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++)
                System.out.print(board[i][j] + " ");
            System.out.println();
        }
        System.out.println("0 1 2 3 4 5 6");
    }

    // Drop disc into the chosen column
    public static boolean dropDisc(char player, int column) {
        for (int i = ROWS - 1; i >= 0; i--) {
            if (board[i][column] == EMPTY_SLOT) {
                board[i][column] = player;
                return true;
            }
        }
        return false;
    }

    // Check for 4 in a row
    public static boolean checkWin(char player) {
        // Horizontal check
        for (int row = 0; row < ROWS; row++)
            for (int col = 0; col <= COLUMNS - 4; col++)
                if (checkLine(player, row, col, 0, 1)) return true;

        // Vertical check
        for (int row = 0; row <= ROWS - 4; row++)
            for (int col = 0; col < COLUMNS; col++)
                if (checkLine(player, row, col, 1, 0)) return true;

        // Diagonal (bottom-left to top-right)
        for (int row = 3; row < ROWS; row++)
            for (int col = 0; col <= COLUMNS - 4; col++)
                if (checkLine(player, row, col, -1, 1)) return true;

        // Diagonal (top-left to bottom-right)
        for (int row = 0; row <= ROWS - 4; row++)
            for (int col = 0; col <= COLUMNS - 4; col++)
                if (checkLine(player, row, col, 1, 1)) return true;

        return false;
    }

    // Check if a line of 4 exists
    public static boolean checkLine(char player, int startRow, int startCol, int rowDir, int colDir) {
        for (int i = 0; i < 4; i++)
            if (board[startRow + i * rowDir][startCol + i * colDir] != player)
                return false;
        return true;
    }

    // Check if board is full
    public static boolean isBoardFull() {
        for (int col = 0; col < COLUMNS; col++)
            if (board[0][col] == EMPTY_SLOT)
                return false;
        return true;
    }
}
