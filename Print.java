// Print class - Overloaded print() methods
public class Print {
    
    // Overloaded print() method - prints integer
    public void print(int number) {
        System.out.println("Integer: " + number);
    }
    
    // Overloaded print() method - prints String
    public void print(String message) {
        System.out.println("String: " + message);
    }
    
    // Overloaded print() method - prints integer and String
    public void print(int number, String message) {
        System.out.println("Integer: " + number + ", String: " + message);
    }
    
    public static void main(String[] args) {
        Print printer = new Print();
        
        System.out.println("=== METHOD OVERLOADING: PRINT METHOD ===\n");
        
        System.out.println("--- Test 1: print(int) ---");
        printer.print(42);
        
        System.out.println("\n--- Test 2: print(String) ---");
        printer.print("Hello, Java!");
        
        System.out.println("\n--- Test 3: print(int, String) ---");
        printer.print(99, "The answer is");
        
        System.out.println("\n--- More Tests ---");
        printer.print(100);
        printer.print("Method Overloading");
        printer.print(2024, "Year");
        
        System.out.println("\n--- Different Arguments ---");
        printer.print(-15);
        printer.print("Polymorphism in Java");
        printer.print(365, "Days in a year");
    }
}
