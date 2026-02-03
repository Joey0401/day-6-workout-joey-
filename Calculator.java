// Calculator class - Method Overloading
public class Calculator {
    
    // Overloaded add() method - adds two integers
    public int add(int a, int b) {
        System.out.println("Adding two integers: " + a + " + " + b);
        return a + b;
    }
    
    // Overloaded add() method - adds two doubles
    public double add(double a, double b) {
        System.out.println("Adding two doubles: " + a + " + " + b);
        return a + b;
    }
    
    // Overloaded add() method - adds three integers
    public int add(int a, int b, int c) {
        System.out.println("Adding three integers: " + a + " + " + b + " + " + c);
        return a + b + c;
    }
    
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        
        System.out.println("=== METHOD OVERLOADING: CALCULATOR ===\n");
        
        System.out.println("--- Test 1: add(int, int) ---");
        int result1 = calc.add(10, 20);
        System.out.println("Result: " + result1);
        
        System.out.println("\n--- Test 2: add(double, double) ---");
        double result2 = calc.add(15.5, 25.3);
        System.out.println("Result: " + result2);
        
        System.out.println("\n--- Test 3: add(int, int, int) ---");
        int result3 = calc.add(5, 10, 15);
        System.out.println("Result: " + result3);
        
        System.out.println("\n--- More Tests ---");
        System.out.println("add(100, 200) = " + calc.add(100, 200));
        System.out.println("add(3.14, 2.86) = " + calc.add(3.14, 2.86));
        System.out.println("add(7, 8, 9) = " + calc.add(7, 8, 9));
    }
}
