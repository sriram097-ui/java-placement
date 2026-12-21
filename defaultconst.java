class defaultconst {
    String name;
    int age;
    
    void display(){
        System.out.println(name);
        System.out.println(age);
    }

    
    public static void main(String[] args){
        defaultconst s1 = new defaultconst();
        s1.display();
    }
}
