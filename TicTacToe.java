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

        int slot = sc.nextInt();

        return slot;
    }

    // Convert Slot to Row and Column
    public static int[] convertPosition(int slot) {

        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;

        return new int[] { row, col };
    }

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        // Initialize Board
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        // Display Board
        System.out.println("Initial Board:");
        displayBoard(board);

        // Toss Logic
        Random random = new Random();

        int toss = random.nextInt(2);

        char userSymbol;
        char computerSymbol;
        String firstPlayer;

        if (toss == 0) {
            userSymbol = 'X';
            computerSymbol = 'O';
            firstPlayer = "User";
        } else {
            userSymbol = 'O';
            computerSymbol = 'X';
            firstPlayer = "Computer";
        }

        // Display Toss Result
        System.out.println("\nToss Result:");
        System.out.println("User Symbol: " + userSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
        System.out.println(firstPlayer + " will play first.");

        // User Slot Input
        int userSlot = userInput();

        System.out.println("User selected slot: " + userSlot);

        // Convert Slot to Row and Column
        int[] position = convertPosition(userSlot);

        System.out.println("Row Index: " + position[0]);
        System.out.println("Column Index: " + position[1]);
    }
}