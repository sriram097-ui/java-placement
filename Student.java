public class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Student name:" + name);
        System.out.println("Student Age:" + age);
    }

    public static void main(String[] args) {
        Student s1 = new Student("ABC", 21);
        Student s2 = new Student("XYZ", 20);
        s1.display();
        s2.display();
    }
}