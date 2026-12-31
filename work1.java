import java.util.*;

public class work1 {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Orange");

        System.out.println(map);

        System.out.println(map.get(2));

        map.remove(3);

        System.out.println(map);

        System.out.println(map.containsKey(1));
    }
}