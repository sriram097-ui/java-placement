
import java.util.Scanner;

public class work5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[100];
        int n = 0, ch, pos, val;

        do {
            System.out.println("\n1.Create Array");
            System.out.println("2.Display Array");
            System.out.println("3.Insert Element");
            System.out.println("4.Delete Element");
            System.out.println("5.Update Element");
            System.out.println("6.Add Element");
            System.out.println("7.Exit");

            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter size: ");
                    n = sc.nextInt();

                    for (int i = 0; i < n; i++) {
                        a[i] = sc.nextInt();
                    }
                    break;

                case 2:
                    for (int i = 0; i < n; i++) {
                        System.out.print(a[i] + " ");
                    }
                    System.out.println();
                    break;

                case 3:
                    System.out.print("Enter position and value: ");
                    pos = sc.nextInt();
                    val = sc.nextInt();

                    for (int i = n; i > pos; i--) {
                        a[i] = a[i - 1];
                    }
                    a[pos] = val;
                    n++;
                    break;

                case 4:
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();

                    for (int i = pos; i < n - 1; i++) {
                        a[i] = a[i + 1];
                    }
                    n--;
                    break;

                case 5:
                    System.out.print("Enter position and value: ");
                    pos = sc.nextInt();
                    val = sc.nextInt();

                    a[pos] = val;
                    break;

                case 6:
                    System.out.print("Enter value: ");
                    val = sc.nextInt();

                    a[n] = val;
                    n++;
                    break;

                case 7:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (ch != 7);

        sc.close();
    }
}
