class Vehicle {
    void sound() {
        System.out.println("Vehicle makes a sound");
    }
}

class Car extends Vehicle {
    @Override
    void sound() {
        System.out.println("Car Horns");
    }
}

class Bike extends Vehicle {
    @Override
    void sound() {
        System.out.println("Bike Rings");
    }
}

public class practice14 {
    public static void main(String[] args) {
        Vehicle vehicle;

        vehicle = new Car();
        vehicle.sound();

        vehicle = new Bike();
        vehicle.sound();
    }
}