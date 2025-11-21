import java.util.Random;
import java.util.Scanner;

public class SnakeAndLaddersGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int player1 = 0;
        int player2 = 0;
        int currentPlayer = 1;

        while (player1 < 100 && player2 < 100) {
            System.out.println("Player " + currentPlayer + "'s turn. Press Enter to roll the dice...");
            scanner.nextLine();

            int dice = random.nextInt(6) + 1;
            System.out.println("Player " + currentPlayer + " rolled a " + dice);

            if (currentPlayer == 1) {
                if (player1 + dice <= 100) {
                    player1 += dice;
                }
                System.out.println("Player 1 is at position " + player1);
                currentPlayer = 2;
            } else {
                if (player2 + dice <= 100) {
                    player2 += dice;
                }
                System.out.println("Player 2 is at position " + player2);
                currentPlayer = 1;
            }

            System.out.println("------------------------");
        }

        if (player1 == 100) {
            System.out.println("Player 1 wins!");
        } else {
            System.out.println("Player 2 wins!");
        }

        scanner.close();
    }
}
