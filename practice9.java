import java.util.*;
public class practice9 {
    public static void main(String[] args) {
        ArrayList<String> subject = new ArrayList<>();
        subject.add("AI");
        subject.add("English");
        subject.add("Data Science");
        subject.add("SQL");
        subject.add("Java");
        ListIterator<String> itr = subject.listIterator();
        System.out.println("Forward:");
        while (itr.hasNext()) {
            String name = itr.next();
            System.out.println(name);
        }
        System.out.println();
        System.out.println("Backward:");
        while(itr.hasPrevious()){
            String name = itr.previous();
            System.out.println(name);

        }
    }
    
}
