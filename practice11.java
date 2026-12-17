public class practice11 {
    String name;
    int rollNumber;
    int marks;

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        practice11 student = new practice11();
        student.name = "John";
        student.rollNumber = 101;
        student.marks = 85;

        student.displayDetails();
    }
}