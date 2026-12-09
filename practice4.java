import java.util.Scanner;
public class practice4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        if (age >= 18) {
            System.out.println("you age is 18 or above your are eligible for voting");
        if (age >= 18) {
            System.out.println("you are eligible for citizen benefits");
        }
    }
        else {
            System.out.println("you are not eligible for voting");
        }


    }
    
}
