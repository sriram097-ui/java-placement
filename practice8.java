import java.util.*;
public class practice8 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    LinkedList<String> movies = new LinkedList<>();
    for(int i = 0;i < 5;i++){
            System.out.println("Enter Your movies:" );
            movies.add(sc.nextLine());
        }
        System.out.println("Movies : " + movies);
        movies.addFirst("Veeram");
        System.out.println(movies);
        movies.addLast("GBU");
        System.out.println(movies);
        System.out.println("First Movies:" + movies.peek());
        movies.poll();
        movies.remove("Luffy");
        System.out.println(movies.contains("GBU"));
        System.out.println("Total Movies:" + movies.size());
        System.out.println("Final Movies:" + movies);
    }
}