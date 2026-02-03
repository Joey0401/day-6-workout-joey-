// Teacher class - Parent class
abstract class Teacher {
    private String name;
    
    public Teacher(String name) {
        this.name = name;
    }
    
    public abstract void teach();
    
    public String getName() {
        return name;
    }
    
    public void displayTeacherInfo() {
        System.out.println("Teacher Name: " + name);
    }
}

// MathTeacher class - Child class extending Teacher
class MathTeacher extends Teacher {
    private String subject;
    
    public MathTeacher(String name, String subject) {
        super(name);
        this.subject = subject;
    }
    
    @Override
    public void teach() {
        System.out.println(getName() + " is teaching " + subject);
    }
    
    public void solveEquation() {
        System.out.println(getName() + " is solving the equation: 2x + 3 = 7");
        System.out.println("Solution: x = 2");
    }
    
    public void displayMathTeacherInfo() {
        System.out.println("=== MATH TEACHER ===");
        displayTeacherInfo();
        System.out.println("Subject: " + subject);
    }
}

// ScienceTeacher class - Child class extending Teacher
public class ScienceTeacher extends Teacher {
    private String specialization;
    
    public ScienceTeacher(String name, String specialization) {
        super(name);
        this.specialization = specialization;
    }
    
    @Override
    public void teach() {
        System.out.println(getName() + " is teaching " + specialization);
    }
    
    public void conductExperiment() {
        System.out.println(getName() + " is conducting a " + specialization + " experiment");
        System.out.println("Step 1: Prepare the materials");
        System.out.println("Step 2: Mix the chemicals");
        System.out.println("Step 3: Observe the reaction");
    }
    
    public void displayScienceTeacherInfo() {
        System.out.println("=== SCIENCE TEACHER ===");
        displayTeacherInfo();
        System.out.println("Specialization: " + specialization);
    }
    
    public static void main(String[] args) {
        System.out.println("=== HIERARCHICAL INHERITANCE: TEACHER SYSTEM ===\n");
        
        MathTeacher mathTeacher = new MathTeacher("Mr. Smith", "Algebra");
        mathTeacher.displayMathTeacherInfo();
        mathTeacher.teach();
        mathTeacher.solveEquation();
        
        System.out.println("\n=== ANOTHER MATH TEACHER ===");
        MathTeacher mathTeacher2 = new MathTeacher("Mrs. Johnson", "Geometry");
        mathTeacher2.displayMathTeacherInfo();
        mathTeacher2.teach();
        mathTeacher2.solveEquation();
        
        System.out.println("\n=== SCIENCE TEACHER ===");
        ScienceTeacher scienceTeacher = new ScienceTeacher("Dr. Williams", "Chemistry");
        scienceTeacher.displayScienceTeacherInfo();
        scienceTeacher.teach();
        scienceTeacher.conductExperiment();
        
        System.out.println("\n=== ANOTHER SCIENCE TEACHER ===");
        ScienceTeacher scienceTeacher2 = new ScienceTeacher("Prof. Davis", "Physics");
        scienceTeacher2.displayScienceTeacherInfo();
        scienceTeacher2.teach();
        scienceTeacher2.conductExperiment();
    }
}
