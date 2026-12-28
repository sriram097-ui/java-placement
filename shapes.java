import java.util.Scanner;

abstract class Shape {
    abstract double getArea();
}
class Circle extends Shape {
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    double getArea() {
        return 3.14 * radius * radius;
    }
}
class Rectangle extends Shape {
    double length;
    double width;
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    double getArea() {
        return length * width;
    }
}
class Triangle extends Shape {
    double base;
    double height;
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    double getArea() {
        return 0.5 * base * height;
    }
}

public class shapes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter circle radius: ");
        double radius = input.nextDouble();
        System.out.print("Enter rectangle length: ");
        double length = input.nextDouble();
        System.out.print("Enter rectangle width: ");
        double width = input.nextDouble();
        System.out.print("Enter triangle base: ");
        double base = input.nextDouble();
        System.out.print("Enter triangle height: ");
        double height = input.nextDouble();
        double circle = new Circle(radius).getArea();
        double rectangle = new Rectangle(length, width).getArea();
        double triangle = new Triangle(base, height).getArea();
        System.out.println("Circle Area: " + circle);
        System.out.println("Rectangle Area: " + rectangle);
        System.out.println("Triangle Area: " + triangle);
        double largest = Math.max(circle, Math.max(rectangle, triangle));
        if (largest == circle) {
            System.out.println("Largest Area: Circle (" + largest + ")");
        } else if (largest == rectangle) {
            System.out.println("Largest Area: Rectangle (" + largest + ")");
        } else {
            System.out.println("Largest Area: Triangle (" + largest + ")");
        }
        input.close();
    }
}