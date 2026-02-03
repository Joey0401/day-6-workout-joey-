// Abstract Employee class with calculateSalary() method
abstract class EmployeeAbstract {
    protected String name;
    protected double baseSalary;
    
    EmployeeAbstract(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    
    abstract double calculateSalary();
    
    void display() {
        System.out.println("Employee: " + name);
        System.out.println("Total Salary: Rs. " + calculateSalary());
    }
}

class FullTimeEmployee extends EmployeeAbstract {
    private double bonus;
    
    FullTimeEmployee(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }
    
    @Override
    double calculateSalary() {
        return baseSalary + bonus;
    }
}

class PartTimeEmployee extends EmployeeAbstract {
    private double hourlyRate;
    private int hoursWorked;
    
    PartTimeEmployee(String name, double hourlyRate, int hoursWorked) {
        super(name, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    
    @Override
    double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

public class EmployeeAbstractSystem {
    public static void main(String[] args) {
        System.out.println("=== Employee Salary System ===\n");
        
        EmployeeAbstract fullTime = new FullTimeEmployee("Alice", 50000, 10000);
        EmployeeAbstract partTime = new PartTimeEmployee("Bob", 500, 40);
        
        fullTime.display();
        System.out.println();
        partTime.display();
    }
}
