import java.util.Random;
import java.util.Scanner;

class project1 {

    static char[] a = {'1','2','3','4','5','6','7','8','9'};

    static Scanner sc = new Scanner(System.in);
    static Random r = new Random();

    // Display Board
    static void display() {
        System.out.println("\n" + a[0] + " | " + a[1] + " | " + a[2]);
        System.out.println("--+---+--");
        System.out.println(a[3] + " | " + a[4] + " | " + a[5]);
        System.out.println("--+---+--");
        System.out.println(a[6] + " | " + a[7] + " | " + a[8]);
    }

    // User Turn
    static void user() {
        System.out.print("Enter position (1-9): ");
        int n = sc.nextInt() - 1;

        if (n >= 0 && n < 9 && a[n] != 'X' && a[n] != 'O') {
            a[n] = 'X';
        } else {
            System.out.println("Invalid position!");
            user();
        }
    }

    // Computer Turn
    static void computer() {
        int n = r.nextInt(9);

        if (a[n] == 'X' || a[n] == 'O') {
            computer();
        } else {
            a[n] = 'O';
            System.out.println("Computer selected: " + (n + 1));
        }
    }

    // Check Winner
    static boolean winner(char p) {
        int[][] win = {
            {0,1,2}, {3,4,5}, {6,7,8},
            {0,3,6}, {1,4,7}, {2,5,8},
            {0,4,8}, {2,4,6}
        };

        for (int[] w : win) {
            if (a[w[0]] == p && a[w[1]] == p && a[w[2]] == p) {
                return true;
            }
        }
        return false;
    }

    // Main Function
    public static void main(String[] args) {

        for (int i = 0; i < 9; i++) {

            display();
            user();

            if (winner('X')) {
                display();
                System.out.println("You Win!");
                return;
            }

            if (i == 8) {
                break;
            }

            computer();

            if (winner('O')) {
                display();
                System.out.println("Computer Wins!");
                return;
            }
        }

        display();
        System.out.println("Match Draw!");

        sc.close();
    }
}

    

