import java.util.Scanner;

public class employee {
    private String employeeName;
    private double basicSalary;

    public employee(String employeeName, double basicSalary) {
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public static employee findHighestSalary(employee[] employees) {
        if (employees.length == 0) {
            throw new IllegalArgumentException("At least one employee is required.");
        }

        employee highestPaid = employees[0];
        for (int i = 1; i < employees.length; i++) {
            if (employees[i].basicSalary > highestPaid.basicSalary) {
                highestPaid = employees[i];
            }
        }
        return highestPaid;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int count = scanner.nextInt();
        scanner.nextLine();

        if (count <= 0) {
            System.out.println("Enter at least one employee.");
            scanner.close();
            return;
        }

        employee[] employees = new employee[count];
        for (int i = 0; i < count; i++) {
            System.out.print("Enter employee name: ");
            String name = scanner.nextLine();
            System.out.print("Enter basic salary: ");
            double salary = scanner.nextDouble();
            scanner.nextLine();
            employees[i] = new employee(name, salary);
        }

        employee highestPaid = findHighestSalary(employees);
        System.out.println("Highest salary: " + highestPaid.getEmployeeName()
                + " - " + highestPaid.getBasicSalary());
        scanner.close();
    }
}
