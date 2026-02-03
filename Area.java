// Area class - Overloaded methods for different shapes
public class Area {
    
    // Overloaded area() method - calculates area of square
    public int area(int side) {
        System.out.println("Calculating area of square with side: " + side);
        return side * side;
    }
    
    // Overloaded area() method - calculates area of rectangle
    public int area(int length, int breadth) {
        System.out.println("Calculating area of rectangle with length: " + length + ", breadth: " + breadth);
        return length * breadth;
    }
    
    // Overloaded area() method - calculates area of circle
    public double area(double radius) {
        System.out.println("Calculating area of circle with radius: " + radius);
        return Math.PI * radius * radius;
    }
    
    public static void main(String[] args) {
        Area areaCalc = new Area();
        
        System.out.println("=== METHOD OVERLOADING: AREA CALCULATOR ===\n");
        
        System.out.println("--- Test 1: Square ---");
        int squareArea = areaCalc.area(5);
        System.out.println("Area of square: " + squareArea + " sq units\n");
        
        System.out.println("--- Test 2: Rectangle ---");
        int rectArea = areaCalc.area(10, 7);
        System.out.println("Area of rectangle: " + rectArea + " sq units\n");
        
        System.out.println("--- Test 3: Circle ---");
        double circleArea = areaCalc.area(4.5);
        System.out.println("Area of circle: " + String.format("%.2f", circleArea) + " sq units\n");
        
        System.out.println("--- More Tests ---");
        System.out.println("Square (8x8): " + areaCalc.area(8) + " sq units");
        System.out.println("Rectangle (15x12): " + areaCalc.area(15, 12) + " sq units");
        System.out.println("Circle (radius 6): " + String.format("%.2f", areaCalc.area(6)) + " sq units");
    }
}
