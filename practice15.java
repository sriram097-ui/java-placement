import java.util.Scanner;

public class practice15 {
    static void calculateTotal(int mark1, int mark2, int mark3) {
        int total = mark1 + mark2 + mark3;
        double average = total / 3.0;

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter 3 marks: ");
        int mark1 = scanner.nextInt();
        int mark2 = scanner.nextInt();
        int mark3 = scanner.nextInt();

        calculateTotal(mark1, mark2, mark3);
        scanner.close();
    }
}