import java.util.Random;
import java.util.Scanner;
public class game {
    static String getChoice(int choice) {
        if (choice == 1) {
            return "Rock";
        } else if (choice == 2) {
            return "Paper";
        } else if (choice == 3) {
            return "Scissors";
        } else {
            return "Invalid";
        }
    }
    static String findWinner(String player, String computer) {
        if (player.equals(computer)) {
            return "Draw"; 
        } else if ((player.equals("Rock") && computer.equals("Scissors"))
                || (player.equals("Paper") && computer.equals("Rock"))
                || (player.equals("Scissors") && computer.equals("Paper"))) {
            return "You win";
        } else {
            return "Computer wins";
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.print("Enter 1 for Rock, 2 for Paper, 3 for Scissors: ");
        int playerChoice = scanner.nextInt();
        if (playerChoice < 1 || playerChoice > 3) {
            System.out.println("Invalid choice");
            scanner.close();
            return;
        }
        int computerChoice = random.nextInt(3) + 1;
        String player = getChoice(playerChoice);
        String computer = getChoice(computerChoice);
        System.out.println("You chose: " + player);
        System.out.println("Computer chose: " + computer);
        System.out.println(findWinner(player, computer));
        scanner.close();
    }
}