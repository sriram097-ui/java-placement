class animal {

    void displayanimal(){
        System.out.println("This is dog. ");

    }
}
class dog extends animal{
    void bark(){
        System.out.println("Dog can bark.");
    }

}
class playing extends dog{
    void ball(){
        System.out.println("Dog like Ball.");

    }

}
public class employees{
    public static void main(String[] args){
        dog b = new dog();
        playing m = new playing();
        b.displayanimal();
        b.bark();
        m.ball();
    }
}