// Person class - Parent class
class Person {
    private String name;
    private int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void displayPersonInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
    
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
}

// Student class - Child class extending Person
public class Student extends Person {
    private int rollNumber;
    private double marks;
    
    public Student(String name, int age, int rollNumber, double marks) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.marks = marks;
    }
    
    public void displayAllDetails() {
        System.out.println("=== STUDENT DETAILS ===");
        displayPersonInfo();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }
    
    public static void main(String[] args) {
        Student student = new Student("Alice", 20, 101, 95.5);
        student.displayAllDetails();
        
        System.out.println("\n=== ANOTHER STUDENT ===");
        Student student2 = new Student("Bob", 21, 102, 87.3);
        student2.displayAllDetails();
    }
}
