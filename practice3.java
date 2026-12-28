import java.util.Scanner;
public class practice3 {
    static void divide() throws ArithmeticException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        double firstNumber = scanner.nextDouble();
        System.out.print("Enter the second number: ");
        double secondNumber = scanner.nextDouble();
        scanner.close();
        if (secondNumber == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        System.out.println("Result: " + firstNumber / secondNumber);
    }
    public static void main(String[] args) {
        try {
            divide();
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}