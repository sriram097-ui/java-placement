import java.util.*;
public class collection {
    public static void main(String[] args) {
        ArrayList<String> city = new ArrayList<>();

        city.add("chennai");
        city.add("dharmapuri");
        city.add("ooty");
        city.add("delhi");

        System.out.println("City:" + city);
        System.out.println("Total City Count:" + city.size());
    }
}
