import java.util.Scanner;
public class exception6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();
        scanner.close();
        if (password.length() < 8) {
            throw new IllegalArgumentException("password must contain at least 9 characters");
        }
        System.out.println("password accepted");
    }
}