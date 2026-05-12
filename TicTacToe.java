import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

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

        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter slot number (1-9): ");

        return sc.nextInt();
    }

    // Convert Slot to Row and Column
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

    // Computer Random Move
    public static void computerMove(char[][] board, char computerSymbol) {

        Random random = new Random();

        while (true) {

            int slot = random.nextInt(9) + 1;

            int[] position = convertPosition(slot);

            int row = position[0];
            int col = position[1];

            boolean isValid = validateMove(board, row, col);

            if (isValid) {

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

        // Display Initial Board
        System.out.println("Initial Board:");
        displayBoard(board);

        // Toss Logic
        Random random = new Random();

        int toss = random.nextInt(2);

        char userSymbol;
        char computerSymbol;

        if (toss == 0) {
            userSymbol = 'X';
            computerSymbol = 'O';
            System.out.println("\nUser plays first");
        } else {
            userSymbol = 'O';
            computerSymbol = 'X';
            System.out.println("\nComputer plays first");
        }

        // User Move
        int userSlot = userInput();

        int[] position = convertPosition(userSlot);

        int row = position[0];
        int col = position[1];

        boolean isValid = validateMove(board, row, col);

        if (isValid) {

            placeMove(board, row, col, userSymbol);

            System.out.println("\nBoard After User Move:");
            displayBoard(board);

        } else {

            System.out.println("Invalid Move");
        }

        // Computer Move
        computerMove(board, computerSymbol);

        System.out.println("\nBoard After Computer Move:");
        displayBoard(board);
    }
}