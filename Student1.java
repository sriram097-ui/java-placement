class Student1 {
    String name = "ABC";

    void display() {
        System.out.println(name);
    }

    void show(Student1 s) {
        s.display();
    }

    void callDisplay() {
        show(this);
    }

    public static void main(String[] args) {
        Student1 s1 = new Student1();
        s1.display();
    }
}
