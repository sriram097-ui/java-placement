import java.util.Scanner;
public class Armstrongnumber {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       int num = scanner.nextInt();
       int original = num;
int digits = 0;
int temp = num;
do {
    digits++;
    temp /= 10;
} while (temp != 0);
int sum = 0;
temp = num;
do {
    int digit = temp % 10;
    int power = 1;
    for (int i = 0; i < digits; i++) {
        power *= digit;
    }
    sum += power;
    temp /= 10;
} while (temp != 0);

if (sum == original) {
    System.out.println("Armstrong number");
} else {
    System.out.println("Not an Armstrong number");
}
    }
}