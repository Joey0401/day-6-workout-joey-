interface BankService {
    void deposit(double amount);
    void withdraw(double amount);
}

class SavingsAccount implements BankService {
    private double balance = 0;
    public void deposit(double amount) {
        balance += amount;
        System.out.println("SavingsAccount: Deposited " + amount + ", Balance: " + balance);
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("SavingsAccount: Withdrawn " + amount + ", Balance: " + balance);
        } else {
            System.out.println("SavingsAccount: Insufficient balance");
        }
    }
}

class CurrentAccount implements BankService {
    private double balance = 0;
    public void deposit(double amount) {
        balance += amount;
        System.out.println("CurrentAccount: Deposited " + amount + ", Balance: " + balance);
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("CurrentAccount: Withdrawn " + amount + ", Balance: " + balance);
        } else {
            System.out.println("CurrentAccount: Insufficient balance");
        }
    }
}

public class BankServiceDemo {
    public static void main(String[] args) {
        BankService s = new SavingsAccount();
        BankService c = new CurrentAccount();
        s.deposit(1000);
        s.withdraw(500);
        c.deposit(2000);
        c.withdraw(2500);
    }
}