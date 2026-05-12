import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    static Scanner sc = new Scanner(System.in);

    // Display Board
    public static void displayBoard(char[][] board) {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }
    }

    // User Input
    public static int userInput() {

        System.out.print("\nEnter slot number (1-9): ");

        return sc.nextInt();
    }

    // Convert Slot
    public static int[] convertPosition(int slot) {

        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;

        return new int[] { row, col };
    }

    // Validate Move
    public static boolean validateMove(char[][] board, int row, int col) {

        if (row < 0 || row > 2 || col < 0 || col > 2) {

            return false;
        }

        return board[row][col] == '-';
    }

    // Place Move
    public static void placeMove(char[][] board, int row, int col, char symbol) {

        board[row][col] = symbol;
    }

    // Check Winner
    public static boolean checkWin(char[][] board, char symbol) {

        // Rows
        for (int i = 0; i < 3; i++) {

            if (board[i][0] == symbol &&
                board[i][1] == symbol &&
                board[i][2] == symbol) {

                return true;
            }
        }

        // Columns
        for (int j = 0; j < 3; j++) {

            if (board[0][j] == symbol &&
                board[1][j] == symbol &&
                board[2][j] == symbol) {

                return true;
            }
        }

        // Main Diagonal
        if (board[0][0] == symbol &&
            board[1][1] == symbol &&
            board[2][2] == symbol) {

            return true;
        }

        // Opposite Diagonal
        if (board[0][2] == symbol &&
            board[1][1] == symbol &&
            board[2][0] == symbol) {

            return true;
        }

        return false;
    }

    // Detect Draw Condition
    public static boolean checkDraw(char[][] board) {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                // Empty cell still exists
                if (board[i][j] == '-') {

                    return false;
                }
            }
        }

        // No empty cells found
        return true;
    }

    // Computer Random Move
    public static void computerMove(char[][] board, char computerSymbol) {

        Random random = new Random();

        while (true) {

            int slot = random.nextInt(9) + 1;

            int[] position = convertPosition(slot);

            int row = position[0];
            int col = position[1];

            if (validateMove(board, row, col)) {

                placeMove(board, row, col, computerSymbol);

                System.out.println("\nComputer selected slot: " + slot);

                break;
            }
        }
    }

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        // Initialize Board
        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                board[i][j] = '-';
            }
        }

        // Toss Logic
        Random random = new Random();

        int toss = random.nextInt(2);

        char userSymbol;
        char computerSymbol;

        boolean userTurn;

        if (toss == 0) {

            userSymbol = 'X';
            computerSymbol = 'O';

            userTurn = true;

            System.out.println("User plays first");

        } else {

            userSymbol = 'O';
            computerSymbol = 'X';

            userTurn = false;

            System.out.println("Computer plays first");
        }

        // Continuous Game Loop
        while (true) {

            displayBoard(board);

            if (userTurn) {

                int slot = userInput();

                int[] position = convertPosition(slot);

                int row = position[0];
                int col = position[1];

                if (validateMove(board, row, col)) {

                    placeMove(board, row, col, userSymbol);

                    // User Win Check
                    if (checkWin(board, userSymbol)) {

                        displayBoard(board);

                        System.out.println("\nUser Wins!");

                        break;
                    }

                    userTurn = false;

                } else {

                    System.out.println("Invalid Move");
                }

            } else {

                computerMove(board, computerSymbol);

                // Computer Win Check
                if (checkWin(board, computerSymbol)) {

                    displayBoard(board);

                    System.out.println("\nComputer Wins!");

                    break;
                }

                userTurn = true;
            }

            // Draw Check
            if (checkDraw(board)) {

                displayBoard(board);

                System.out.println("\nMatch Draw!");

                break;
            }
        }
    }
}