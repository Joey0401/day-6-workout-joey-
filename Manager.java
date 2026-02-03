// Employee class - Parent class
class Employee {
    private String name;
    private double salary;
    
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    public void displayEmployeeInfo() {
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
    }
    
    public String getName() {
        return name;
    }
    
    public double getSalary() {
        return salary;
    }
}

// Developer class - Child class extending Employee
class Developer extends Employee {
    private String programmingLanguage;
    
    public Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }
    
    public void code() {
        System.out.println(getName() + " is coding in " + programmingLanguage);
    }
    
    public void displayDeveloperInfo() {
        System.out.println("=== DEVELOPER ===");
        displayEmployeeInfo();
        System.out.println("Language: " + programmingLanguage);
    }
}

// Manager class - Child class extending Employee
public class Manager extends Employee {
    private int teamSize;
    
    public Manager(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }
    
    public void manageTeam() {
        System.out.println(getName() + " is managing a team of " + teamSize + " members");
    }
    
    public void displayManagerInfo() {
        System.out.println("=== MANAGER ===");
        displayEmployeeInfo();
        System.out.println("Team Size: " + teamSize);
    }
    
    public static void main(String[] args) {
        System.out.println("=== REAL-WORLD HIERARCHY: EMPLOYEE MANAGEMENT ===\n");
        
        Developer developer = new Developer("Alice", 80000, "Java");
        developer.displayDeveloperInfo();
        developer.code();
        
        System.out.println("\n=== ANOTHER DEVELOPER ===");
        Developer developer2 = new Developer("Bob", 85000, "Python");
        developer2.displayDeveloperInfo();
        developer2.code();
        
        System.out.println("\n=== MANAGER ===");
        Manager manager = new Manager("Charlie", 120000, 5);
        manager.displayManagerInfo();
        manager.manageTeam();
        
        System.out.println("\n=== ANOTHER MANAGER ===");
        Manager manager2 = new Manager("Diana", 130000, 8);
        manager2.displayManagerInfo();
        manager2.manageTeam();
    }
}
