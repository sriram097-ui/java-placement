public class work2 {
    static class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
    }
}

static class Student extends Person {
    int rollNumber;
    int mark1, mark2, mark3;

    Student(String name, int age, int rollNumber,
            int mark1, int mark2, int mark3) {

        super(name, age);

        this.rollNumber = rollNumber;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    @Override
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Total Marks: " + calculateTotal());

        double avg = calculateAverage();

        System.out.printf("Average: %.2f%n", avg);

        if (avg >= 90) {
            System.out.println("Grade: A");
        }
        else if (avg >= 75) {
            System.out.println("Grade: B");
        }
        else if (avg >= 50) {
            System.out.println("Grade: C");
        }
        else {
            System.out.println("Grade: Fail");
        }
    }
}

class Main {
    public static void main(String[] args) {
        Student s = new Student("Kumar", 20, 101, 90, 85, 95);
        s.displayDetails();
    }
} 
}