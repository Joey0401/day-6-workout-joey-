// Account class - Parent class
class Account {
    private String accountNumber;
    private double balance;
    
    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    
    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: $" + balance);
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public void setBalance(double newBalance) {
        this.balance = newBalance;
    }
}

// LoanAccount class - Child class extending Account
public class LoanAccount extends Account {
    private double loanAmount;
    private double interestRate; // Annual interest rate
    private int loanDurationMonths;
    
    public LoanAccount(String accountNumber, double balance, double loanAmount, double interestRate, int durationMonths) {
        super(accountNumber, balance);
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.loanDurationMonths = durationMonths;
    }
    
    public double calculateEMI() {
        // EMI = [P * r * (1 + r)^n] / [(1 + r)^n - 1]
        // P = Principal (loan amount)
        // r = Monthly interest rate
        // n = Number of months
        
        double monthlyRate = interestRate / 100 / 12;
        double numerator = loanAmount * monthlyRate * Math.pow(1 + monthlyRate, loanDurationMonths);
        double denominator = Math.pow(1 + monthlyRate, loanDurationMonths) - 1;
        
        return numerator / denominator;
    }
    
    public void displayLoanDetails() {
        System.out.println("=== LOAN ACCOUNT ===");
        displayAccountInfo();
        System.out.println("Loan Amount: $" + loanAmount);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Loan Duration: " + loanDurationMonths + " months");
    }
    
    public void displayEMI() {
        double emi = calculateEMI();
        double totalAmount = emi * loanDurationMonths;
        double totalInterest = totalAmount - loanAmount;
        
        System.out.println("=== EMI CALCULATION ===");
        System.out.println("Monthly EMI: $" + String.format("%.2f", emi));
        System.out.println("Total Amount to Pay: $" + String.format("%.2f", totalAmount));
        System.out.println("Total Interest: $" + String.format("%.2f", totalInterest));
    }
    
    public static void main(String[] args) {
        System.out.println("=== EXTENDING FUNCTIONALITY: LOAN ACCOUNT SYSTEM ===\n");
        
        LoanAccount loan1 = new LoanAccount("ACC001", 5000, 100000, 8.5, 60);
        loan1.displayLoanDetails();
        loan1.displayEMI();
        
        System.out.println("\n=== ANOTHER LOAN ACCOUNT ===");
        LoanAccount loan2 = new LoanAccount("ACC002", 10000, 250000, 7.5, 120);
        loan2.displayLoanDetails();
        loan2.displayEMI();
        
        System.out.println("\n=== HOME LOAN ACCOUNT ===");
        LoanAccount homeLoan = new LoanAccount("ACC003", 50000, 500000, 6.5, 240);
        homeLoan.displayLoanDetails();
        homeLoan.displayEMI();
        
        System.out.println("\n=== CAR LOAN ACCOUNT ===");
        LoanAccount carLoan = new LoanAccount("ACC004", 15000, 300000, 9.0, 84);
        carLoan.displayLoanDetails();
        carLoan.displayEMI();
    }
}
