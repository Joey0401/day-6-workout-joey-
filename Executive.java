// Employee class - Parent class
class Employee {
    protected String name;
    protected double salary;
    
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    public double calculateBonus() {
        // Default bonus: 5% of salary
        return salary * 0.05;
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
        System.out.println("Bonus: $" + String.format("%.2f", calculateBonus()));
    }
    
    public String getName() {
        return name;
    }
    
    public double getSalary() {
        return salary;
    }
}

// Developer class - Child class overriding calculateBonus()
class Developer extends Employee {
    private String programmingLanguage;
    
    public Developer(String name, double salary, String language) {
        super(name, salary);
        this.programmingLanguage = language;
    }
    
    @Override
    public double calculateBonus() {
        // Developer bonus: 10% of salary
        return salary * 0.10;
    }
    
    public void displayInfo() {
        System.out.println("Developer");
        super.displayInfo();
        System.out.println("Language: " + programmingLanguage);
    }
}

// Manager class - Child class overriding calculateBonus()
class Manager extends Employee {
    private int teamSize;
    
    public Manager(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }
    
    @Override
    public double calculateBonus() {
        // Manager bonus: 15% of salary + 1% per team member
        return (salary * 0.15) + (teamSize * (salary * 0.01));
    }
    
    public void displayInfo() {
        System.out.println("Manager");
        super.displayInfo();
        System.out.println("Team Size: " + teamSize);
    }
}

// Executive class - Another override example
public class Executive extends Employee {
    private double performanceScore;
    
    public Executive(String name, double salary, double performanceScore) {
        super(name, salary);
        this.performanceScore = performanceScore;
    }
    
    @Override
    public double calculateBonus() {
        // Executive bonus: 20% + performance-based increase
        return (salary * 0.20) + (salary * performanceScore / 100);
    }
    
    public void displayInfo() {
        System.out.println("Executive");
        super.displayInfo();
        System.out.println("Performance Score: " + performanceScore);
    }
    
    public static void main(String[] args) {
        System.out.println("=== METHOD OVERRIDE: EMPLOYEE BONUS (SAME METHOD, DIFFERENT LOGIC) ===\n");
        
        // Using parent reference with different child types
        Employee emp1 = new Developer("Alice", 80000, "Java");
        Employee emp2 = new Manager("Bob", 100000, 5);
        Employee emp3 = new Executive("Charlie", 150000, 85);
        Employee emp4 = new Employee("David", 50000);
        
        System.out.println("--- Employee 1: Developer ---");
        emp1.displayInfo();
        
        System.out.println("\n--- Employee 2: Manager ---");
        emp2.displayInfo();
        
        System.out.println("\n--- Employee 3: Executive ---");
        emp3.displayInfo();
        
        System.out.println("\n--- Employee 4: Regular Employee ---");
        emp4.displayInfo();
        
        System.out.println("\n--- Array of Employees (Polymorphic) ---");
        Employee[] employees = {
            new Developer("Eve", 75000, "Python"),
            new Manager("Frank", 120000, 8),
            new Executive("Grace", 200000, 90),
            new Employee("Henry", 45000),
            new Developer("Ivy", 85000, "C++")
        };
        
        System.out.println("--- Calculating bonuses for all employees ---\n");
        double totalBonus = 0;
        for (Employee employee : employees) {
            System.out.println("Name: " + employee.getName());
            System.out.println("Salary: $" + employee.getSalary());
            double bonus = employee.calculateBonus();
            System.out.println("Bonus: $" + String.format("%.2f", bonus));
            totalBonus += bonus;
            System.out.println();
        }
        
        System.out.println("=== SUMMARY ===");
        System.out.println("Total Employees: " + employees.length);
        System.out.println("Total Bonus Amount: $" + String.format("%.2f", totalBonus));
    }
}
