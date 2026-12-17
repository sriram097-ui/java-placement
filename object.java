class student {
    String name;
}

public class object {
    static void changeName(student s) {
        s.name = "XYZ";
    }

    public static void main(String[] args) {
        student s1 = new student();
        s1.name = "ABCD";
        System.out.println("Before: " + s1.name);
        changeName(s1);
        System.out.println("After: " + s1.name);
    }
}
