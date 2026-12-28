import java.util.Scanner;

class InvalidMarksException extends Exception {
    InvalidMarksException(String message) {
        super(message);
    }
}

public class practice1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student marks (0-100): ");
        int marks = scanner.nextInt();
        scanner.close();

        try {
            if (marks < 0 || marks > 100) {
                throw new InvalidMarksException("Marks must be between 0 and 100.");
            }

            if (marks >= 35) {
                System.out.println("Student passed.");
            } else {
                System.out.println("Student failed.");
            }
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}
