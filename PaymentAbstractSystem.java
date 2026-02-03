// Abstract Payment class with pay() method
abstract class PaymentAbstract {
    abstract void pay(double amount);
    
    void showPaymentMethod() {
        System.out.println("Processing payment through: " + getClass().getSimpleName());
    }
}

class UPIPayment extends PaymentAbstract {
    private String upiId;
    
    UPIPayment(String upiId) {
        this.upiId = upiId;
    }
    
    @Override
    void pay(double amount) {
        System.out.println("UPI Payment via " + upiId);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Payment successful!");
    }
}

class CreditCardPayment extends PaymentAbstract {
    private String cardNumber;
    
    CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    
    @Override
    void pay(double amount) {
        System.out.println("Credit Card Payment");
        System.out.println("Card: " + cardNumber.substring(cardNumber.length() - 4));
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Processing fee: Rs. " + (amount * 0.02));
        System.out.println("Payment successful!");
    }
}

public class PaymentAbstractSystem {
    public static void main(String[] args) {
        System.out.println("=== Payment System ===\n");
        
        PaymentAbstract upi = new UPIPayment("user@upi");
        PaymentAbstract card = new CreditCardPayment("1234567890123456");
        
        upi.showPaymentMethod();
        upi.pay(500);
        
        System.out.println();
        
        card.showPaymentMethod();
        card.pay(1000);
    }
}
