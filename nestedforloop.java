public class nestedforloop {
    public static void main(String[] args) {
        for(int i = 1; i <= 90; i++){
            for(int j = 1; j <= 90 - i; j++){
                System.out.print(" ");
            }
            for(int k = 1; k <= 2 * i - 1; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
