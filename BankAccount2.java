public class BankAccount2 {
    private double balance;
    
    public BankAccount2(double initialBalance) {
        if (initialBalance > 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
        }
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
            System.out.println("Amount deposited: $" + amount);
            System.out.println("New balance: $" + balance);
        } else {
            System.out.println("Error: Deposit amount must be greater than 0!");
        }
    }
    
    public void withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawal successful!");
                System.out.println("Amount withdrawn: $" + amount);
                System.out.println("Remaining balance: $" + balance);
            } else {
                System.out.println("Error: Insufficient balance!");
                System.out.println("Current balance: $" + balance);
                System.out.println("Requested amount: $" + amount);
            }
        } else {
            System.out.println("Error: Withdrawal amount must be greater than 0!");
        }
    }
    
    public double getBalance() {
        return balance;
    }
    
    public static void main(String[] args) {
        BankAccount2 account = new BankAccount2(5000);
        
        System.out.println("=== BANK ACCOUNT OPERATIONS ===\n");
        
        System.out.println("--- Initial Balance ---");
        System.out.println("Balance: $" + account.getBalance());
        
        System.out.println("\n--- Deposit $1000 ---");
        account.deposit(1000);
        
        System.out.println("\n--- Withdraw $2000 ---");
        account.withdraw(2000);
        
        System.out.println("\n--- Attempt to Withdraw More Than Balance ---");
        account.withdraw(10000);
        
        System.out.println("\n--- Try Invalid Deposit (Negative) ---");
        account.deposit(-500);
        
        System.out.println("\n--- Try Invalid Withdrawal (Negative) ---");
        account.withdraw(-100);
        
        System.out.println("\n--- Final Balance ---");
        System.out.println("Balance: $" + account.getBalance());
    }
}
