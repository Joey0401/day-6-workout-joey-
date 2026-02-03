// Shape class - Parent class
abstract class Shape {
    protected String color;
    
    public Shape(String color) {
        this.color = color;
    }
    
    public abstract double area();
    
    public void displayColor() {
        System.out.println("Color: " + color);
    }
}

// Circle class - Child class overriding area()
class Circle extends Shape {
    private double radius;
    
    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }
    
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
    
    public void displayInfo() {
        System.out.println("Circle");
        displayColor();
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + String.format("%.2f", area()));
    }
}

// Rectangle class - Child class overriding area()
public class Rectangle extends Shape {
    private double length;
    private double width;
    
    public Rectangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }
    
    @Override
    public double area() {
        return length * width;
    }
    
    public void displayInfo() {
        System.out.println("Rectangle");
        displayColor();
        System.out.println("Length: " + length + ", Width: " + width);
        System.out.println("Area: " + String.format("%.2f", area()));
    }
    
    public static void main(String[] args) {
        System.out.println("=== METHOD OVERRIDE: SHAPE AREA (RUNTIME DECISION) ===\n");
        
        // Using parent reference with child objects (Runtime Decision)
        Shape s1 = new Circle("Blue", 5);
        Shape s2 = new Rectangle("Red", 10, 8);
        
        System.out.println("--- Runtime Decision: Which area() to call? ---");
        System.out.println("Shape s1 holds Circle object");
        System.out.println("Area: " + String.format("%.2f", s1.area()));
        
        System.out.println("\nShape s2 holds Rectangle object");
        System.out.println("Area: " + String.format("%.2f", s2.area()));
        
        System.out.println("\n--- Using Array of Parent Type ---");
        Shape[] shapes = {
            new Circle("Green", 3),
            new Rectangle("Yellow", 5, 4),
            new Circle("Purple", 6),
            new Rectangle("Orange", 12, 8)
        };
        
        System.out.println("--- Calculating areas polymorphically ---");
        double totalArea = 0;
        for (int i = 0; i < shapes.length; i++) {
            System.out.println("\nShape " + (i + 1));
            if (shapes[i] instanceof Circle) {
                System.out.println("Type: Circle");
            } else if (shapes[i] instanceof Rectangle) {
                System.out.println("Type: Rectangle");
            }
            double area = shapes[i].area();
            System.out.println("Area: " + String.format("%.2f", area));
            totalArea += area;
        }
        
        System.out.println("\nTotal Area: " + String.format("%.2f", totalArea));
    }
}
