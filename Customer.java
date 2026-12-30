import java.util.*;

public class Customer {
    public static void main(String[] args) {

        LinkedList<String> queue = new LinkedList<>();

        queue.add("Arun");
        queue.add("Banu");
        queue.add("Charan");
        queue.add("Divya");

        System.out.println("Queue: " + queue);

        queue.addFirst("Kumar");
        System.out.println("After addFirst: " + queue);

        queue.addLast("Ravi");
        System.out.println("After addLast: " + queue);

        System.out.println("First: " + queue.peekFirst());
        System.out.println("Last: " + queue.peekLast());

        System.out.println("Served: " + queue.poll());
        System.out.println("Queue: " + queue);

        if (!queue.isEmpty()) {
            queue.removeLast();
        }

        System.out.println("After removeLast: " + queue);

        System.out.println("Search Arun: " + queue.contains("Arun"));

        System.out.println("Remaining Customers: " + queue);

        System.out.println("Is Empty: " + queue.isEmpty());
    }
}
