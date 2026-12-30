import java.util.*;

public class Undo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vector<String> actions = new Vector<>();

        Stack<String> stack = new Stack<>();

        actions.add("Type Hello");
        actions.add("Type Java");
        actions.add("Delete Word");
        actions.add("Bold Text");

        for (String a : actions) {
            stack.push(a);
        }

        System.out.println("Vector: " + actions);

        System.out.println("Recent Action: " + stack.peek());

        if (!stack.empty()) {
            System.out.println("Undo: " + stack.pop());
        }

        System.out.println("After Undo: " + stack);

        System.out.print("Enter New Action: ");
        String newAction = sc.nextLine();

        stack.push(newAction);

        System.out.println("After Push: " + stack);

        System.out.print("Enter action to search: ");
        String search = sc.nextLine();

        System.out.println("Position: " + stack.search(search));

        System.out.println("Is Empty: " + stack.empty());

        System.out.println("Final Stack: " + stack);

        System.out.println("Original Vector: " + actions);
    }
}