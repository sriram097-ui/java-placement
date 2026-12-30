import java.util.*;

public class Movie {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<String> movies = new ArrayList<>();

        movies.add("Vikram");
        movies.add("Jailer");
        movies.add("Leo");
        movies.add("Master");

        System.out.println("Movies: " + movies);

        System.out.print("Enter position: ");
        int pos = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new movie: ");
        String name = sc.nextLine();

        if (pos >= 0 && pos <= movies.size()) {
            movies.add(pos, name);
        } else {
            System.out.println("Invalid position");
        }

        System.out.print("Enter movie to remove: ");
        String remove = sc.nextLine();
        movies.remove(remove);

        System.out.print("Enter movie to search: ");
        String search = sc.nextLine();
        System.out.println(movies.contains(search));

        System.out.print("Enter index: ");
        int index = sc.nextInt();

        if (index >= 0 && index < movies.size()) {
            System.out.println(movies.get(index));
        } else {
            System.out.println("Invalid index");
        }

        Collections.sort(movies);

        System.out.println("Final Movies: " + movies);
        System.out.println("Total Movies: " + movies.size());
    }
}
