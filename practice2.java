import java.util.Scanner;
public class practice2 {
    static void checkage(int age) throws Exception{
        if (age < 18){
            throw new Exception("Not Eligible.");
        }
        System.out.println("Eligible for Registration.");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age:");
        int age = sc.nextInt();
        try {
            checkage(age);
        } catch (Exception e) {
            System.out.println("Error");
        }
        sc.close();
    }
}