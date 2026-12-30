import java.util.*;
public class practice13 {
    public static void main(String[] args) {
        TreeSet<Double> prices = new TreeSet<>();

        prices.add(499.99);
        prices.add(149.50);
        prices.add(899.00);
        prices.add(299.99);
        prices.add(75.25);

        System.out.println("Prices in ascending order: " + prices);
        System.out.println("Prices in descending order: " + prices.descendingSet());
        System.out.println("Smallest price in Stores: " + prices.first());
        System.out.println("Largest price Stores: " + prices.last());
    }
}