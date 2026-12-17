public class methodoverload {
    static int sub(int a , int b){
        return a - b;
    }
    static int sub(int a , int b , int c){
        return a - b - c;
    }
    static double sub(double a , double b){
        return a - b;
    }
    public static void main(String[] args){
        System.out.println(sub(10, 20));
        System.out.println(sub(30, 40, 50));
        System.out.println(sub(10.5, 20.5));
    }
}
