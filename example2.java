public class example2 {
    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = "ABC";
        String s3 = "Java";
        String s4 = new StringBuilder("Java").toString();
        String s5 = new String("Python");
        String s6 = "Java";

        System.out.println(s1 == s2);
        System.out.println(s1 == s4);
        System.out.println(s1.equals(s4));
        System.out.println(s3.equals(s4));
        System.out.println(s1.equals(s6));
        System.out.println(s1.equalsIgnoreCase(s6));
    }
}
