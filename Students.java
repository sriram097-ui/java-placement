class Students {
    String name;
    int age;
    String department;
    Students() {
        this("Unknown", 0, "Not Assign");
    }
    Students(String name) {
        this(name, 30, "AI&DS");
    }
    Students(String name, int age) {
        this(name, age, "CSE");
    }
    Students(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
    }
    public static void main(String[] args) {
        Students student1 = new Students();
        Students student2 = new Students("surya");
        Students student3 = new Students("shanmugam", 20);
        student1.display();
        student2.display();
        student3.display();
    }
}