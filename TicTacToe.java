import java.util.Random;

public class TicTacToe {

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        // Initialize board with '-'
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        // Print Empty Board
        System.out.println("Initial Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }

        // UC2 : Toss to decide first player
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

        // Display Result
        System.out.println("\nToss Result:");
        System.out.println("User Symbol: " + userSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
        System.out.println(firstPlayer + " will play first.");
    }
}