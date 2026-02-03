public class ATM2 {
    private double balance;
    private int pin;
    private static final int MAX_ATTEMPTS = 3;
    
    public ATM2(double initialBalance, int pin) {
        this.balance = initialBalance;
        this.pin = pin;
    }
    
    public boolean validatePin(int enteredPin) {
        if (enteredPin == pin) {
            return true;
        } else {
            return false;
        }
    }
    
    public void withdraw(int enteredPin, double amount) {
        if (!validatePin(enteredPin)) {
            System.out.println("Error: Invalid PIN!");
            System.out.println("Withdrawal denied.");
            return;
        }
        
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive!");
            return;
        }
        
        if (amount > balance) {
            System.out.println("Error: Insufficient balance!");
            System.out.println("Current balance: $" + balance);
            System.out.println("Requested amount: $" + amount);
            return;
        }
        
        balance -= amount;
        System.out.println("Withdrawal successful!");
        System.out.println("Amount withdrawn: $" + amount);
        System.out.println("Remaining balance: $" + balance);
    }
    
    public void checkBalance(int enteredPin) {
        if (!validatePin(enteredPin)) {
            System.out.println("Error: Invalid PIN!");
            return;
        }
        System.out.println("Current balance: $" + balance);
    }
    
    public void deposit(int enteredPin, double amount) {
        if (!validatePin(enteredPin)) {
            System.out.println("Error: Invalid PIN!");
            return;
        }
        
        if (amount <= 0) {
            System.out.println("Error: Deposit amount must be positive!");
            return;
        }
        
        balance += amount;
        System.out.println("Deposit successful!");
        System.out.println("Amount deposited: $" + amount);
        System.out.println("New balance: $" + balance);
    }
    
    public static void main(String[] args) {
        ATM2 atm = new ATM2(5000, 1234);
        
        System.out.println("=== SECURE ATM SYSTEM ===\n");
        
        System.out.println("--- Check Balance with Correct PIN (1234) ---");
        atm.checkBalance(1234);
        
        System.out.println("\n--- Check Balance with Wrong PIN (9999) ---");
        atm.checkBalance(9999);
        
        System.out.println("\n--- Withdraw $1000 with Correct PIN (1234) ---");
        atm.withdraw(1234, 1000);
        
        System.out.println("\n--- Attempt Withdrawal with Wrong PIN (5555) ---");
        atm.withdraw(5555, 500);
        
        System.out.println("\n--- Deposit $2000 with Correct PIN (1234) ---");
        atm.deposit(1234, 2000);
        
        System.out.println("\n--- Attempt Withdrawal More Than Balance with Correct PIN ---");
        atm.withdraw(1234, 10000);
        
        System.out.println("\n--- Attempt Negative Withdrawal with Correct PIN ---");
        atm.withdraw(1234, -500);
        
        System.out.println("\n--- Final Balance Check with Correct PIN ---");
        atm.checkBalance(1234);
    }
}
