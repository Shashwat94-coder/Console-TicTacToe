import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    // Method to display board
    public static void displayBoard(char[][] board) {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Method to accept user input
    public static int userInput() {

        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter slot number (1-9): ");

        int slot = sc.nextInt();

        return slot;
    }

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        // Initialize board
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        // Display board
        System.out.println("Initial Board:");
        displayBoard(board);

        // UC2 Toss Logic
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

        // Display toss result
        System.out.println("\nToss Result:");
        System.out.println("User Symbol: " + userSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
        System.out.println(firstPlayer + " will play first.");

        // UC3 User Input
        int userSlot = userInput();

        System.out.println("User selected slot: " + userSlot);
    }
}