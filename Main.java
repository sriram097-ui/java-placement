class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void processPayment() {
        System.out.println("Payment");
    }
}

class UPIPayment extends Payment {
    UPIPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("UPI Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using UPI");
    }
}

class CreditCardPayment extends Payment {
    CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Credit Card Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Credit Card");
    }
}

class CashPayment extends Payment {
    CashPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Cash Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Cash");
    }
}

public class Main {
    public static void main(String[] args) {

        Payment p;

        p = new UPIPayment(1500);
        p.processPayment();

        System.out.println();

        p = new CreditCardPayment(2500);
        p.processPayment();

        System.out.println();

        p = new CashPayment(500);
        p.processPayment();
    }
}