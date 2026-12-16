public class stringbuilderfull {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("HELLO");
        sb.append("WELCOME");
        System.out.println(sb.toString());

        sb.insert(5,"SRIRAM");
        System.out.println(sb.toString());

        sb.delete(2,4);
        System.out.println(sb.toString());

        sb.deleteCharAt(5);
        System.out.println(sb.toString());

        sb.replace(6, 10, "WORLD");
        System.out.println(sb.toString());

        sb.reverse();
        System.out.println(sb.toString());

        System.out.println(String.valueOf(sb.length()));
        System.out.println(sb.capacity());


    }

}

