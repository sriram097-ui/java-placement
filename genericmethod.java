public class genericmethod {
    public static <T , U> void display(T name, U mark){
        System.out.println("Student Name:" + name);
        System.out.println("Student Mark:" + mark);
    }
    public static void main(String[] args) {
        display(" Stefin Surya" , 90);
        display("Sakthi" , 90);
    }
}   