import java.util.Scanner;
public class practice3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number1:");
        int num1 = sc.nextInt();
        System.out.println("Enter your number2:");
        int num2 = sc.nextInt();
        if (num1 > num2)
        {
            System.out.println("your number1 is larger than number2");
        }
        else if (num1 < num2)
        {
            System.out.println("your number1 is smaller than number2");
        }
        else
        {
            System.out.println("your number1 is equal to number2");
        }
        sc.close();
    }
    
}
