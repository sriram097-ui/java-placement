class animal {

    void displayanimal(){
        System.out.println("Animals");

    }
}
class dog extends animal{
    void bark(){
        System.out.println("Dog can bark.");
    }

}
class cat extends animal{
    void food(){
        System.out.println("Cat like Fish.");

    }

}
public class employees{
    public static void main(String[] args){
        dog b = new dog();
        cat m = new cat();
        b.displayanimal();
        b.bark();
        m.food();
    }
}