import java.util.Scanner;
public class ladderelaeif {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark:");
        int mark = sc.nextInt();

        if (mark >= 90&& mark <= 100) {
            System.out.println("You have scored an A grade.");
        }
        else if (mark >= 80 && mark < 90) {
            System.out.println("You have scored a B grade.");
        }
        else if (mark >= 70 && mark < 80) {
            System.out.println("You have scored a C grade.");
        }
        else if (mark >= 60 && mark < 70) {
            System.out.println("You have scored a D grade.");
        }
        else if (mark < 60 && mark >= 0) {
            System.out.println("You have scored an F grade.");
        }
        else {
            System.out.println("Invalid mark.");
        }
        sc.close();
}
}
