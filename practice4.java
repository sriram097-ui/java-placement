import java.util.Scanner;
public class practice4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the product Quantity:");
        int q =  sc.nextInt();
        sc.close();
        if(q <= 0){
            throw new IllegalArgumentException("Product Quantity cannot be zero or negative");
        }else{
            int totalPrice = q * 100;
            System.out.println("Total Price : " + totalPrice);
        }   
    }
}