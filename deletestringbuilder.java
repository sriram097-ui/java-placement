public class deletestringbuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("HELLO");
        sb.delete( 1,4);
        System.out.println(sb.toString());
    }
}


