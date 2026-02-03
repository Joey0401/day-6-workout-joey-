// Payment class - Parent class
abstract class Payment {
    protected double amount;
    protected String transactionId;
    
    public Payment(double amount, String transactionId) {
        this.amount = amount;
        this.transactionId = transactionId;
    }
    
    public abstract void processPayment();
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public double getAmount() {
        return amount;
    }
}

// UPI class - Child class overriding processPayment()
class UPI extends Payment {
    private String phoneNumber;
    
    public UPI(double amount, String transactionId, String phoneNumber) {
        super(amount, transactionId);
        this.phoneNumber = phoneNumber;
    }
    
    @Override
    public void processPayment() {
        System.out.println("Processing UPI Payment");
        System.out.println("Amount: $" + amount);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Status: UPI Payment Successful!");
    }
}

// CreditCard class - Child class overriding processPayment()
class CreditCard extends Payment {
    private String cardNumber;
    private String cardHolder;
    
    public CreditCard(double amount, String transactionId, String cardNumber, String cardHolder) {
        super(amount, transactionId);
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }
    
    @Override
    public void processPayment() {
        System.out.println("Processing Credit Card Payment");
        System.out.println("Amount: $" + amount);
        System.out.println("Card Number: **** **** **** " + cardNumber.substring(cardNumber.length() - 4));
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Status: Credit Card Payment Successful!");
    }
}

// Wallet class - Another child class
public class Wallet extends Payment {
    private String walletId;
    
    public Wallet(double amount, String transactionId, String walletId) {
        super(amount, transactionId);
        this.walletId = walletId;
    }
    
    @Override
    public void processPayment() {
        System.out.println("Processing Wallet Payment");
        System.out.println("Amount: $" + amount);
        System.out.println("Wallet ID: " + walletId);
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Status: Wallet Payment Successful!");
    }
    
    public static void main(String[] args) {
        System.out.println("=== METHOD OVERRIDE: PAYMENT PROCESSING (POLYMORPHIC BEHAVIOR) ===\n");
        
        // Polymorphic array of Payment types
        Payment[] payments = {
            new UPI(500, "TXN001", "9876543210"),
            new CreditCard(1500, "TXN002", "1234567890123456", "John Doe"),
            new Wallet(300, "TXN003", "WALLET123"),
            new UPI(750, "TXN004", "9123456789"),
            new CreditCard(2000, "TXN005", "9876543210987654", "Jane Smith")
        };
        
        System.out.println("--- Processing Multiple Payments ---\n");
        
        double totalAmount = 0;
        for (int i = 0; i < payments.length; i++) {
            System.out.println("--- Payment " + (i + 1) + " ---");
            payments[i].processPayment();
            totalAmount += payments[i].getAmount();
            System.out.println();
        }
        
        System.out.println("=== PAYMENT SUMMARY ===");
        System.out.println("Total Payments: " + payments.length);
        System.out.println("Total Amount: $" + totalAmount);
    }
}
