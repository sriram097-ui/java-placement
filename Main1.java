public class Main1 {
    private static class Student {
        private String name;
        private int mark;
        Student(String name, int mark) {
            this.name = name;
            setMark(mark);
        }
        public String getName() {
            return name;
        }
        public int getMark() {
            return mark;
        }
        public void setMark(int mark) {
            if (mark >= 0 && mark <= 100) {
                this.mark = mark;
            } else {
                throw new IllegalArgumentException("Mark must be between 0 and 100");
            }
        }
        public void display() {
            System.out.println("Student name: " + name);
            System.out.println("Mark: " + mark);
        }
    }
    public static void main(String[] args) {
        Student student = new Student("ABC", 85);
        student.display();
    }
}
