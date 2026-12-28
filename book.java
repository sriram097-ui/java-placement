import java.util.ArrayList;
import java.util.Scanner;
public class book {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> books = new ArrayList<>();
        int choice;
        do {
            System.out.println("\n1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Remove Book");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter book name: ");
                    String book = sc.nextLine();
                    books.add(book);
                    System.out.println("Book added successfully");
                    break;
                case 2:
                    System.out.println("Library Books:");
                    for (String b : books) {
                        System.out.println(b);
                    }
                    break;
                case 3:
                    System.out.print("Enter book name to remove: ");
                    String remove = sc.nextLine();
                    if (books.remove(remove)) {
                        System.out.println("Book removed");
                    } else {
                        System.out.println("Book not found");
                    }
                    break;
                case 4:
                    System.out.println("Thank you");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);
        sc.close();
    }
}