public class Employee {
    private String name;
    private double basicSalary;
    private static final double HRA_PERCENTAGE = 0.20;
    private static final double DA_PERCENTAGE = 0.10;
    
    public Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }
    
    public double calculateHRA() {
        return basicSalary * HRA_PERCENTAGE;
    }
    
    public double calculateDA() {
        return basicSalary * DA_PERCENTAGE;
    }
    
    public double calculateGrossSalary() {
        return basicSalary + calculateHRA() + calculateDA();
    }
    
    public void displaySalaryDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: $" + basicSalary);
        System.out.println("HRA (20%): $" + calculateHRA());
        System.out.println("DA (10%): $" + calculateDA());
        System.out.println("Gross Salary: $" + calculateGrossSalary());
    }
    
    public static void main(String[] args) {
        Employee emp1 = new Employee("Alice", 50000);
        Employee emp2 = new Employee("Bob", 60000);
        
        System.out.println("--- Employee 1 Salary Details ---");
        emp1.displaySalaryDetails();
        
        System.out.println("\n--- Employee 2 Salary Details ---");
        emp2.displaySalaryDetails();
    }
}
