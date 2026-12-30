import java.util.*;

class Employee implements Comparable<Employee>{
    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int compareTo(Employee e){
        return Integer.compare(this.salary, e.salary);
    }
}

public class practice10{
    public static void main(String[] args){
        ArrayList<Employee> emp = new ArrayList<Employee>();
        emp.add(new Employee(101, "AAA", 85000));
        emp.add(new Employee(102, "BBB", 75000));
        emp.add(new Employee(103, "XYZ", 65000));
        emp.add(new Employee(104, "ZSE", 55000));

        Collections.sort(emp);
        System.out.println("Employees Sorted By Salary In Ascending Order:");
        for(Employee e : emp){
            System.out.println(e.id + " " + e.name + " " + e.salary);
        }
    }
}