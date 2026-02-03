// Bank class - Parent class
class Bank {
    protected double balance;
    protected String accountHolder;
    
    public Bank(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }
    
    public void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: $" + balance);
    }
    
    public double getBalance() {
        return balance;
    }
}

// SavingsAccount class - Child class extending Bank
class SavingsAccount extends Bank {
    private static final double INTEREST_RATE = 0.05; // 5% per annum
    
    public SavingsAccount(String accountHolder, double initialBalance) {
        super(accountHolder, initialBalance);
    }
    
    public void addInterest() {
        double interest = balance * INTEREST_RATE;
        balance += interest;
        System.out.println(accountHolder + " earned interest: $" + interest);
        System.out.println("New balance after interest: $" + balance);
    }
    
    public void displaySavingsAccountInfo() {
        System.out.println("=== SAVINGS ACCOUNT ===");
        displayBalance();
        System.out.println("Interest Rate: " + (INTEREST_RATE * 100) + "%");
    }
}

// CurrentAccount class - Child class extending Bank
public class CurrentAccount extends Bank {
    private static final double MONTHLY_CHARGE = 10.0;
    
    public CurrentAccount(String accountHolder, double initialBalance) {
        super(accountHolder, initialBalance);
    }
    
    public void deductCharges() {
        balance -= MONTHLY_CHARGE;
        System.out.println("Monthly charge deducted from " + accountHolder + ": $" + MONTHLY_CHARGE);
        System.out.println("New balance after charges: $" + balance);
    }
    
    public void displayCurrentAccountInfo() {
        System.out.println("=== CURRENT ACCOUNT ===");
        displayBalance();
        System.out.println("Monthly Charge: $" + MONTHLY_CHARGE);
    }
    
    public static void main(String[] args) {
        System.out.println("=== SPECIALIZED CHILD BEHAVIOR ===\n");
        
        SavingsAccount savings = new SavingsAccount("John", 1000);
        savings.displaySavingsAccountInfo();
        savings.addInterest();
        
        System.out.println("\n=== ANOTHER SAVINGS ACCOUNT ===");
        SavingsAccount savings2 = new SavingsAccount("Sarah", 5000);
        savings2.displaySavingsAccountInfo();
        savings2.addInterest();
        
        System.out.println("\n=== CURRENT ACCOUNT ===");
        CurrentAccount current = new CurrentAccount("Mike", 2000);
        current.displayCurrentAccountInfo();
        current.deductCharges();
        
        System.out.println("\n=== ANOTHER CURRENT ACCOUNT ===");
        CurrentAccount current2 = new CurrentAccount("Emma", 3000);
        current2.displayCurrentAccountInfo();
        current2.deductCharges();
        
        System.out.println("\n=== MULTIPLE OPERATIONS ===");
        System.out.println("--- Savings Account After 3 Months ---");
        savings.addInterest();
        savings.addInterest();
        savings.addInterest();
        
        System.out.println("\n--- Current Account After 2 Months ---");
        current.deductCharges();
        current.deductCharges();
    }
}
