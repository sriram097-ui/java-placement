import java.util.Scanner;
public class conditionaloperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your mark:");

        int mark = sc.nextInt();

        String result = (mark >= 35) ? "you are pass" : "you are fail";
        
        System.out.println(result);
    }
    
}
