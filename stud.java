interface Study {
    void study();
}
interface Exam {
    void takeExam();
}
class Student implements Study, Exam {
    public void study() {
        System.out.println("Student is studying.");
    }
    public void takeExam() {
        System.out.println("Student is taking an exam.");
    }
}
public class stud {
    public static void main(String[] args) {
        Student student = new Student();
        student.study();
        student.takeExam();
    }
}