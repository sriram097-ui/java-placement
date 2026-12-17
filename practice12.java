public class practice12 {
    static void checkEvenOrOdd(int a) {
        if (a % 2 == 0) {
            System.out.println(a + " is an even number.");
        } else {
            System.out.println(a + " is an odd number.");
        }
    }
    public static void main(String[] args) {
        checkEvenOrOdd(56789021);
    }
}