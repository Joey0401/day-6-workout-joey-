public class EmployeeSalary {
    private String name;
    private double salary;
    
    public EmployeeSalary(String name) {
        this.name = name;
        this.salary = 0;
    }
    
    public void setSalary(double salary) {
        if (salary < 0) {
            System.out.println("Error: Salary cannot be negative!");
            System.out.println("Attempted to set: $" + salary);
        } else {
            this.salary = salary;
            System.out.println("Salary set successfully for " + name);
            System.out.println("New salary: $" + salary);
        }
    }
    
    public double getSalary() {
        return salary;
    }
    
    public String getName() {
        return name;
    }
    
    public void displayEmployeeInfo() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: $" + salary);
    }
    
    public static void main(String[] args) {
        EmployeeSalary emp1 = new EmployeeSalary("John");
        EmployeeSalary emp2 = new EmployeeSalary("Sarah");
        EmployeeSalary emp3 = new EmployeeSalary("Mike");
        
        System.out.println("=== EMPLOYEE SALARY MANAGEMENT ===\n");
        
        System.out.println("--- Employee 1: Setting valid salary (50000) ---");
        emp1.setSalary(50000);
        emp1.displayEmployeeInfo();
        
        System.out.println("\n--- Employee 2: Setting valid salary (65000) ---");
        emp2.setSalary(65000);
        emp2.displayEmployeeInfo();
        
        System.out.println("\n--- Employee 3: Attempting negative salary (-5000) ---");
        emp3.setSalary(-5000);
        
        System.out.println("\n--- Employee 3: Setting valid salary (45000) ---");
        emp3.setSalary(45000);
        emp3.displayEmployeeInfo();
        
        System.out.println("\n--- Attempting to set salary to 0 (Valid) ---");
        emp1.setSalary(0);
        System.out.println("Current salary: $" + emp1.getSalary());
        
        System.out.println("\n--- Updating Employee 1 salary to 75000 ---");
        emp1.setSalary(75000);
        System.out.println("Retrieved salary: $" + emp1.getSalary());
    }
}
