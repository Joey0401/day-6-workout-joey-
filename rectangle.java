// Shape class - Parent class
abstract class Shape {
    protected String color;
    
    public Shape(String color) {
        this.color = color;
    }
    
    abstract double calculateArea();
    
    public void displayColor() {
        System.out.println("Color: " + color);
    }
}

// Circle class - Child class extending Shape
class Circle extends Shape {
    private double radius;
    
    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }
    
    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
    
    public void displayCircleInfo() {
        System.out.println("=== CIRCLE ===");
        displayColor();
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + calculateArea());
    }
}

// Rectangle class - Child class extending Shape
public class rectangle extends Shape {
    private double length;
    private double width;
    
    public rectangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }
    
    @Override
    double calculateArea() {
        return length * width;
    }
    
    public void displayRectangleInfo() {
        System.out.println("=== RECTANGLE ===");
        displayColor();
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + calculateArea());
    }
    
    public static void main(String[] args) {
        System.out.println("=== ONE PARENT, MULTIPLE CHILDREN ===\n");
        
        Circle circle = new Circle("Blue", 5);
        circle.displayCircleInfo();
        
        System.out.println("\n=== ANOTHER SHAPE ===");
        rectangle rectangle = new rectangle("Red", 10, 8);
        rectangle.displayRectangleInfo();
        
        System.out.println("\n=== DIFFERENT CIRCLE ===");
        Circle circle2 = new Circle("Green", 7);
        circle2.displayCircleInfo();
        
        System.out.println("\n=== COMPARING AREAS ===");
        System.out.println("Circle area: " + circle.calculateArea());
        System.out.println("Rectangle area: " + rectangle.calculateArea());
    }
}
