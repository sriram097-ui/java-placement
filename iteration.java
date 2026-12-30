import java.util.*;
public class iteration {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Kiwi");
        fruits.add("Jack Fruit");

        Iterator<String> itr = fruits.iterator();

        while (itr.hasNext()) {
            String fruit = itr.next();
            if (fruit.equals("apple")) {
                itr.remove();
            }
        }
        System.out.println("Updated Fruits List:");
        System.out.println(fruits);
    }
}
