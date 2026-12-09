    import java.util.Scanner;
    public class scanner {
        public static void main(String[] args) {
            Scanner sc  = new Scanner(System.in);
            
            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            System.out.println("Enter your marks:");
            double marks = sc.nextDouble();

            System.out.println(name);
            System.out.println(age);
            System.out.println(marks);

            System.out.println("Enter your salary:");
            float salary = sc.nextFloat();

            System.out.println("Enter your backlogs:");
            boolean backlogs = sc.nextBoolean();

            System.out.println(salary);
            System.out.println(backlogs);
            sc.close();


        }

}
