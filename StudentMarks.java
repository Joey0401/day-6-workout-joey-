public class StudentMarks {
    private String name;
    private int marks;
    
    public StudentMarks(String name) {
        this.name = name;
        this.marks = 0;
    }
    
    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
            System.out.println("Marks set successfully for " + name);
            System.out.println("Marks: " + marks);
        } else {
            System.out.println("Error: Invalid marks! Marks must be between 0 and 100.");
            System.out.println("Attempted to set: " + marks);
        }
    }
    
    public int getMarks() {
        return marks;
    }
    
    public String getName() {
        return name;
    }
    
    public void displayStudentInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
    }
    
    public static void main(String[] args) {
        StudentMarks student1 = new StudentMarks("Alice");
        StudentMarks student2 = new StudentMarks("Bob");
        StudentMarks student3 = new StudentMarks("Charlie");
        
        System.out.println("=== STUDENT MARKS MANAGEMENT ===\n");
        
        System.out.println("--- Student 1: Setting valid marks (85) ---");
        student1.setMarks(85);
        student1.displayStudentInfo();
        
        System.out.println("\n--- Student 2: Setting valid marks (92) ---");
        student2.setMarks(92);
        student2.displayStudentInfo();
        
        System.out.println("\n--- Student 3: Attempting invalid marks (150) ---");
        student3.setMarks(150);
        
        System.out.println("\n--- Student 3: Attempting invalid marks (-10) ---");
        student3.setMarks(-10);
        
        System.out.println("\n--- Student 3: Setting valid marks (78) ---");
        student3.setMarks(78);
        student3.displayStudentInfo();
        
        System.out.println("\n--- Boundary Test: Setting marks to 0 ---");
        StudentMarks student4 = new StudentMarks("David");
        student4.setMarks(0);
        System.out.println("Marks retrieved: " + student4.getMarks());
        
        System.out.println("\n--- Boundary Test: Setting marks to 100 ---");
        student4.setMarks(100);
        System.out.println("Marks retrieved: " + student4.getMarks());
    }
}
