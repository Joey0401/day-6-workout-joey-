// Abstract Shape class with area() and display() methods
abstract class Shape {
    abstract double area();
    
    void display() {
        System.out.println("This is a shape with area: " + area());
    }
}

class CircleShape extends Shape {
    private double radius;
    
    CircleShape(double radius) {
        this.radius = radius;
    }
    
    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class RectangleShape extends Shape {
    private double length, width;
    
    RectangleShape(double length, double width) {
        this.length = length;
        this.width = width;
    }
    
    @Override
    double area() {
        return length * width;
    }
}

public class ShapeAbstract {
    public static void main(String[] args) {
        Shape circle = new CircleShape(5);
        Shape rectangle = new RectangleShape(4, 6);
        
        System.out.println("=== Shape Abstract Class Example ===");
        circle.display();
        rectangle.display();
    }
}
