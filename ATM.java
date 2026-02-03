public class ATM {
    private double balance;
    
    public ATM(double initialBalance) {
        this.balance = initialBalance;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
            System.out.println("Amount deposited: $" + amount);
            System.out.println("Current balance: $" + balance);
        } else {
            System.out.println("Invalid deposit amount! Please enter a positive value.");
        }
    }
    
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount! Please enter a positive value.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds!");
            System.out.println("Available balance: $" + balance);
            System.out.println("Requested amount: $" + amount);
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Amount withdrawn: $" + amount);
            System.out.println("Current balance: $" + balance);
        }
    }
    
    public void checkBalance() {
        System.out.println("Your current balance is: $" + balance);
    }
    
    public static void main(String[] args) {
        ATM atm = new ATM(1000);
        
        System.out.println("=== ATM SIMULATION ===\n");
        
        System.out.println("--- Initial Balance Check ---");
        atm.checkBalance();
        
        System.out.println("\n--- Deposit Operation ---");
        atm.deposit(500);
        
        System.out.println("\n--- Withdraw Operation ---");
        atm.withdraw(300);
        
        System.out.println("\n--- Another Deposit ---");
        atm.deposit(200);
        
        System.out.println("\n--- Attempt Withdrawal More Than Balance ---");
        atm.withdraw(2000);
        
        System.out.println("\n--- Final Balance Check ---");
        atm.checkBalance();
        
        System.out.println("\n--- Invalid Withdrawal Amount ---");
        atm.withdraw(-100);
    }
}
