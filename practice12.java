import java.util.*;
public class practice12 {
    public static void main(String[] args){
        LinkedHashSet<String> courses = new LinkedHashSet<>(); 

        courses.add("Java");
        courses.add("CSS");
        courses.add("Java");
        courses.add("C++");
        courses.add("Python");
        courses.add("C");
        courses.add("R");
        courses.add("R");

        System.out.println(courses.contains("CSS"));
        courses.remove("R");
        System.out.println("Total Courses:" + courses);
        System.out.println("Total Number of Courses:" + courses.size());
    }
}