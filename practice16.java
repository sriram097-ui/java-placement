class Employee {
    protected double salary;
    Employee(double salary) {
        this.salary = salary;
    }
    double calculateBonus() {
        return salary * 0.10;
    }
}

class Manager extends Employee {
    Manager(double salary) {
        super(salary);
    }

    @Override
    double calculateBonus() {
        return salary * 0.15;
    }
}

public class practice16 {
    public static void main(String[] args) {
        Manager manager = new Manager(50000);
        System.out.println("Salary: " + manager.salary);
        System.out.println("Manager bonus: " + manager.calculateBonus());
    }
}