import java.util.*;
public class practice6 {
    public static void main(String[] args) {
        ArrayList<Double> salary = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        
        for(int i = 0;i < 5;i++){
            System.out.print("Enter Your Salary:" );
            salary.add(sc.nextDouble());
        }
        System.out.println("Salaries : " + salary);
        System.out.println("Number of Salaries : " + salary.size());

        System.out.println(salary.contains(25000.00));

        salary.set(1,76000.00);
        System.out.println("Updated Salaries: " + salary);

    }
}
