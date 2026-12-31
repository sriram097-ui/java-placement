class Box<T>{
    T value;

    Box(T value){
        this.value = value;
    }
    void display(){
        System.out.println("Value:" + value);
    }
}
public class genericclass {
    public static void main(String[] args) {
        Box<Integer> o1 = new Box<>(100);
        Box<String> o2 = new Box<>("Java");
        Box<Double> o3 = new Box<>(89.07);

        o1.display();
        o2.display();
        o3.display();
    }
}