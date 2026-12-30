import java.util.*;
public class Sorting {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(85);
        marks.add(75);
        marks.add(65);
        marks.add(55);
        marks.add(45);
        marks.add(35);

        Collections.sort(marks);
        System.out.println("Ascending Order:");
        System.out.println(marks);
        
        Collections.sort(marks, Collections.reverseOrder());
        System.out.println("Descending Order:");
        System.out.println(marks);
    }
}