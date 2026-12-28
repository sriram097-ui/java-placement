public class empl {
    String name;
    double salary;

    empl(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void showSalary() {
        System.out.println(name + "'s salary: " + salary);
    }

    public static void main(String[] args) {
        empl first = new empl("Surya", 35000);
        empl second = new empl("Arun", 16000);

        first.showSalary();
        second.showSalary();
    }
}
