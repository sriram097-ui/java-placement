class overriding {
    void sound() {
        System.out.println("Animals make sound");
    }
}

class Dog extends overriding {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends overriding {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

class Main {
    public static void main(String[] args) {
        overriding animal = new overriding();
        overriding dog = new Dog();
        overriding cat = new Cat();

        animal.sound();
        dog.sound();
        cat.sound();
    }
}