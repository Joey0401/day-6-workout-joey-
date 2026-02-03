// SalaryCalculator class - Overloaded calculateSalary() methods
public class SalaryCalculator {
    
    // Overloaded calculateSalary() method - calculates salary with basic only
    public double calculateSalary(double basic) {
        double hra = basic * 0.20; // 20% HRA
        double da = basic * 0.10;  // 10% DA
        double totalSalary = basic + hra + da;
        
        System.out.println("Basic Salary: $" + basic);
        System.out.println("HRA (20%): $" + hra);
        System.out.println("DA (10%): $" + da);
        System.out.println("Total Salary: $" + totalSalary);
        
        return totalSalary;
    }
    
    // Overloaded calculateSalary() method - calculates salary with basic and bonus
    public double calculateSalary(double basic, double bonus) {
        double hra = basic * 0.20;
        double da = basic * 0.10;
        double totalSalary = basic + hra + da + bonus;
        
        System.out.println("Basic Salary: $" + basic);
        System.out.println("HRA (20%): $" + hra);
        System.out.println("DA (10%): $" + da);
        System.out.println("Bonus: $" + bonus);
        System.out.println("Total Salary: $" + totalSalary);
        
        return totalSalary;
    }
    
    public static void main(String[] args) {
        SalaryCalculator salaryCalc = new SalaryCalculator();
        
        System.out.println("=== METHOD OVERLOADING: SALARY CALCULATION ===\n");
        
        System.out.println("--- Test 1: calculateSalary(basic) ---");
        double salary1 = salaryCalc.calculateSalary(50000);
        System.out.println("Net Salary: $" + salary1);
        
        System.out.println("\n--- Test 2: calculateSalary(basic, bonus) ---");
        double salary2 = salaryCalc.calculateSalary(60000, 5000);
        System.out.println("Net Salary: $" + salary2);
        
        System.out.println("\n--- Employee 1: Without Bonus ---");
        double emp1 = salaryCalc.calculateSalary(45000);
        System.out.println("Final Salary: $" + emp1);
        
        System.out.println("\n--- Employee 2: With Bonus ---");
        double emp2 = salaryCalc.calculateSalary(55000, 8000);
        System.out.println("Final Salary: $" + emp2);
        
        System.out.println("\n--- Employee 3: Senior Developer ---");
        double emp3 = salaryCalc.calculateSalary(80000, 15000);
        System.out.println("Final Salary: $" + emp3);
    }
}
