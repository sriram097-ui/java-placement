public class Swap {
    public static void main(String[] args) {
        int first = 10;
        int second = 20;

        int temporary = first;
        first = second;
        second = temporary;

        System.out.println("After swapping:");
        System.out.println("First number: " + first);
        System.out.println("Second number: " + second);
    }
}
