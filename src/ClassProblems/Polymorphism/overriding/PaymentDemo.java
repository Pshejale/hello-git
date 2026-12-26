class Payment {

    void pay(double amount) {
        System.out.println("Processing payment: " + amount);
    }
}

class UPIPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI");
    }
}

//class CardPayment extends Payment {
//
//    @Override
//    void pay(double amount) {
//        System.out.println("Paid Rs." + amount + " using Card");
//    }
//}

class CashPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Cash");
    }
}

public class PaymentDemo {

    public static void main(String[] args) {

        Payment payment;

        payment = new UPIPayment();
        payment.pay(1000);

//        payment = new CardPayment();
//        payment.pay(2000);

        payment = new CashPayment();
        payment.pay(500);
    }
}