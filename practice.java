import java.util.Scanner;

class Employee {
    protected String name;
    protected double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double calSalary() {
        return baseSalary;
    }
}

class Manager extends Employee {
    Manager(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    double calSalary() {
        return baseSalary + (baseSalary * 1.20);
    }
}

class Intern extends Employee {
    Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    double calSalary() {
        return baseSalary * 0.50;
    }
}

public class practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 0;i < n;i++){
            String name = sc.nextLine();
            double baseSalary = sc.nextDouble();
            sc.nextLine();
            Employee employee;
            if(i % 2 == 0){
                employee = new Manager(name, baseSalary);
            }
            else{
                employee = new Intern(name, baseSalary);
            }
            System.out.println(employee.name + ":" + employee.calSalary());
        }
        sc.close();
    }
}