class thismethod {
    void add(){
        int a = 123;
        int b = 456;
        System.out.println(a+b);
    }
    void display(){
        System.out.println("Calling add method");
        this.add();

    }
    
    public static void main(String[] args) {
        thismethod t1 = new thismethod();
        t1.display();

    }
}

