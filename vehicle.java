public abstract class vehicle {
    String brand;

    void start() {
        System.out.println("Vehicle Started.");
    }

    abstract void fuelType();

    static class Car extends vehicle {
        void fuelType() {
            System.out.println("Diesel.");
        }
    }

    static class Bike extends vehicle {
        void fuelType() {
            System.out.println("Petrol.");
        }
    }

    public static void main(String[] args) {
        vehicle v;

        v = new Car();
        v.start();
        v.fuelType();

        v = new Bike();
        v.start();
        v.fuelType();
    }
}
