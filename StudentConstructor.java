public class Student {
    private String name;
    private int age;
    private int rollNumber;
    
    // Default constructor
    public Student() {
        this.name = "Unknown";
        this.age = 0;
        this.rollNumber = 0;
        System.out.println("Default constructor called");
    }
    
    // Constructor with name only
    public Student(String name) {
        this.name = name;
        this.age = 0;
        this.rollNumber = 0;
        System.out.println("Constructor with name called");
    }
    
    // Constructor with name and age
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.rollNumber = 0;
        System.out.println("Constructor with name and age called");
    }
    
    // Full constructor with all parameters
    public Student(String name, int age, int rollNumber) {
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        System.out.println("Full constructor called");
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
    }
    
    public static void main(String[] args) {
        System.out.println("=== CONSTRUCTOR OVERLOADING: STUDENT CLASS ===\n");
        
        System.out.println("--- Test 1: Default Constructor ---");
        Student student1 = new Student();
        student1.displayInfo();
        
        System.out.println("\n--- Test 2: Constructor with Name ---");
        Student student2 = new Student("Alice");
        student2.displayInfo();
        
        System.out.println("\n--- Test 3: Constructor with Name and Age ---");
        Student student3 = new Student("Bob", 20);
        student3.displayInfo();
        
        System.out.println("\n--- Test 4: Full Constructor ---");
        Student student4 = new Student("Charlie", 21, 101);
        student4.displayInfo();
        
        System.out.println("\n--- More Examples ---");
        System.out.println("--- Student 5 ---");
        Student student5 = new Student("Diana", 19, 102);
        student5.displayInfo();
        
        System.out.println("\n--- Student 6 ---");
        Student student6 = new Student("Eve");
        student6.displayInfo();
        
        System.out.println("\n--- Student 7 ---");
        Student student7 = new Student();
        student7.displayInfo();
    }
}
