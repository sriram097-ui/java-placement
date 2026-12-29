import java.util.Scanner;
public class practice5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number1:");
        int num1 = sc.nextInt();
        System.out.println("Enter number2:");
        int num2 = sc.nextInt();
        System.out.println("Enter number3:");
        int num3 = sc.nextInt();
        if (num1 > num2 && num1 > num3) {
            System.out.println("number1 is the largest");
        if (num2 > num1 && num2 > num3) {
            System.out.println("number2 is the largest");
        }
        if (num3 > num1 && num3 > num2) {
            System.out.println("number3 is the largest");
        }
        
    }
        sc.close();
    }
    
    }
