class parameterized {
    String name;
    int age;

    parameterized(String n, int a) {
        name = n;
        age = a;
    }

    void display(){
        System.out.println(name);
        System.out.println(age);
    }

    public static void main(String[] args){
        parameterized s1 = new parameterized("ABC",30);
        parameterized s2 = new parameterized("DEF", 20);
        s1.display();
        s2.display();
    }
}
