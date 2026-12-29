import java.util.*;

public class practice5 {
    public static void main(String[] args) {
        List<String> things = new ArrayList<>();
        things.add("Apple");
        things.add("Milk");
        things.add("Bread");
        things.add("Curd");
        things.add("Butter");
        things.add("Orange");

        System.out.println("Things:" + things);

        things.set(1, "Rice");
        System.out.println("After Update:" + things);

        String fourthThing = things.get(3);
        if (things.contains(fourthThing)) {
            System.out.println("4th element " + fourthThing + " Exists.");
        } else {
            System.out.println("The thing is not contained.");
        }

        things.remove(4);
        System.out.println("After Deleting 5th Element:" + things);
    }
}