public class Circle {
    private double radius;
    private static final double PI = Math.PI;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    public double calculateArea() {
        return PI * radius * radius;
    }
    
    public void displayCircleInfo() {
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + calculateArea());
    }
    
    public static void main(String[] args) {
        Circle circle1 = new Circle(5);
        Circle circle2 = new Circle(7.5);
        
        System.out.println("--- Circle 1 ---");
        circle1.displayCircleInfo();
        
        System.out.println("\n--- Circle 2 ---");
        circle2.displayCircleInfo();
    }
}
