public class BankAccount {
    private String accountHolderName;
    private double balance;
    
    public BankAccount(String accountHolderName, double initialBalance) {
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful! Amount: $" + amount);
            System.out.println("New Balance: $" + balance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful! Amount: $" + amount);
            System.out.println("New Balance: $" + balance);
        } else if (amount > balance) {
            System.out.println("Insufficient funds! Current balance: $" + balance);
        } else {
            System.out.println("Invalid withdrawal amount!");
        }
    }
    
    public void displayAccountDetails() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Current Balance: $" + balance);
    }
    
    public static void main(String[] args) {
        BankAccount account = new BankAccount("John Doe", 1000);
        
        System.out.println("--- Initial Account Details ---");
        account.displayAccountDetails();
        
        System.out.println("\n--- Deposit Operation ---");
        account.deposit(500);
        
        System.out.println("\n--- Withdrawal Operation ---");
        account.withdraw(300);
        
        System.out.println("\n--- Attempt to Withdraw More Than Balance ---");
        account.withdraw(1500);
        
        System.out.println("\n--- Final Account Details ---");
        account.displayAccountDetails();
    }
}
