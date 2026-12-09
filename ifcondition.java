import java.util.Scanner;
public class ifcondition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        if (age >= 4)
        {
            System.out.println("You are eligible for school");
        }
        else
        {
            System.out.println("You are not eligible for school");
        }
        sc.close();

    }
}
