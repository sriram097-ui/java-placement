class ThisExample {
    String name;
    int age;

    // Calls the parameterized constructor
    ThisExample() {
        this("Unknown", 0);
    }

    ThisExample(String name) {
        this(name, 18);
    }

    ThisExample(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        ThisExample student1 = new ThisExample();
        ThisExample student2 = new ThisExample("Surya");
        ThisExample student3 = new ThisExample("Shanmugam", 20);

        student1.display();
        student2.display();
        student3.display();
    }
}