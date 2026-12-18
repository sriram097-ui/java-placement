public class sumdigit {
    static int sumOfDigits(int num) {
        int sum = 0;

        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        int num = 1234;
        int sum = sumOfDigits(num);
        System.out.println("Sum of digits = " + sum);
    }
}