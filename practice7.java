import java.util.Scanner;

public class practice7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your amount:");
        int amount = sc.nextInt();
        if (amount >= 5000) {
            System.out.println("Enter your membership type:");
            String membership = sc.next();
            if (membership.equals("premium")){
                double discount = amount * 0.2;
                System.out.println("you get 20% discount");
                System.out.println("Your amount after discount is: " + (amount - discount));
            }
            else if (membership.equals("gold")){
                double discount = amount * 0.1;
                System.out.println("you get 10% discount");
                System.out.println("Your amount after discount is: " + (amount - discount));
            }
            else if(amount>2000&&amount<5000){
                double discount = amount * 0.05;
                System.out.println("you get 5% discount");
                System.out.println("Your amount after discount is: " + (amount - discount));
            }
            else{
                System.out.println("No discount available");
            }
        
        sc.close();
    }
}    
}