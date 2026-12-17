public class variable {
    static void change(int y) {
        y = 10000;
        System.out.println("first salary: " + y);
    }
    public static void main(String[] args) {
        int a = 25000;
        System.out.println("second salary: " + a);
        change(a);
        System.out.println("final increment: " + a);
    }
}
