interface OnlinePayment {
    void processPayment(double amount);
}

class Paytm implements OnlinePayment {
    public void processPayment(double amount) {
        System.out.println("Paytm payment of Rs." + amount + " processed.");
    }
}

class GooglePay implements OnlinePayment {
    public void processPayment(double amount) {
        System.out.println("GooglePay payment of Rs." + amount + " processed.");
    }
}

public class OnlinePaymentDemo {
    public static void main(String[] args) {
        OnlinePayment p1 = new Paytm();
        OnlinePayment p2 = new GooglePay();
        p1.processPayment(500);
        p2.processPayment(1000);
    }
}