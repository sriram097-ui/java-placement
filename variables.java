public class variables {
    public int salary = 30000;
    protected int age = 20;
    public String name = "XYZ";
    String dept = "IT";

    public void displayDetails() {
        System.out.println("Salary: " + salary);
        System.out.println("Age: " + age);
        System.out.println("Name: " + name);
        System.out.println("Department: " + dept);
    }
}

class Main {
    public static void main(String[] args) {
        variables employee = new variables();
        employee.displayDetails();
    }
}
