public class polymorphism {
    int add(int a, int b){
        return a + b;
    }
    int add(int a, int b, int c){
        return a + b + c;
    }
    double add(double a, double b){
        return a + b;
    }
    double add(double a, int b){
        return a + b;
    }
    double add(int a, double b){
        return a + b;
    }
    public static void main(String[] args){
        polymorphism s1 = new polymorphism();
        System.out.println(s1.add(5,6));
        System.out.println(s1.add(7,6,8));
        System.out.println(s1.add(45.0 , 34.0));
        System.out.println(s1.add(45.0 , 23));
        System.out.println(s1.add(45 , 34.0));
    }
}