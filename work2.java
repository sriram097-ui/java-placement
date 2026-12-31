import java.util.*;

public class work2 {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Orange");

        System.out.println(map);

        System.out.println(map.get(1));

        map.put(2, "Mango");

        System.out.println(map);

        map.remove(3);

        System.out.println(map);
    }
}