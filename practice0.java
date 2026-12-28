import java.util.Scanner;
public class practice0 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter employee name: ");
            String employeeName = scanner.nextLine().trim();
            if (employeeName.isEmpty()) {
                throw new IllegalArgumentException("Employee name cannot be empty.");
            }
            double basicSalary;
            double bonus;
            try {
                System.out.print("Enter basic salary: ");
                basicSalary = Double.parseDouble(scanner.nextLine().trim());
                System.out.print("Enter bonus: ");
                bonus = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid numeric input. Enter salary and bonus as numbers.");
                return;
            }
            if (!Double.isFinite(basicSalary) || !Double.isFinite(bonus)
                    || basicSalary < 0 || bonus < 0) {
                throw new IllegalArgumentException("Salary and bonus must be valid non-negative amounts.");
            }
            double finalSalary = basicSalary + bonus;
            System.out.println("Employee: " + employeeName);
            System.out.println("Final salary: " + finalSalary);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid employee details: " + e.getMessage());
        }
    }
}