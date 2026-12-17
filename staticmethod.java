public class staticmethod {
    String name;

    // Static method
    static void displayCollage() {
        System.out.println("ABC College of Engineering");
    }

    // Instance method
    void displayName() {
        System.out.println("Student Name:" + name);
    }

    public static void main(String[] args) {
        staticmethod.displayCollage();

        staticmethod s1 = new staticmethod();
        s1.name = "John";
        staticmethod s2 = new staticmethod();
        s2.name = "Alice";
        s1.displayName();
        s2.displayName();
    }
}