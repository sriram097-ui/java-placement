import java.util.*;

public class work3 {
    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(3, "Orange");
        map.put(1, "Apple");
        map.put(2, "Banana");

        System.out.println(map);

        System.out.println(map.get(2));

        map.remove(3);

        System.out.println(map);

        System.out.println(map.firstKey());

        System.out.println(map.lastKey());
    }
}
