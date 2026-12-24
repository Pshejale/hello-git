package Day7_liveclass;
interface PaymentMethod {
    boolean pay(double amount);
}

class UpiPayment implements PaymentMethod {
    String upiId;

    UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid Rs " + amount + " via UPI: " + upiId);
        return true;
    }
}

class CardPayment implements PaymentMethod {
    String cardNumber;

    CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid Rs " + amount + " via Card");
        return true;
    }
}

class wallet implements PaymentMethod{

    @Override
    public boolean pay(double amount){
        System.out.println("paid "+ amount+"using wallet");
        return true;
    }
}
class CashOnDelivery implements PaymentMethod {

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid Rs " + amount + " via Cash");
        return true;
    }
}

class Checkout {

    void placeOrder(double total, PaymentMethod method) {
        if (method.pay(total)) {
            System.out.println("Order confirmed!");
        }
    }
}

public class Payment_inter {
    public static void main(String[] args) {

        Checkout chkt = new Checkout();

        chkt.placeOrder(234.0, new UpiPayment("krish@okaxis"));
        chkt.placeOrder(500.0, new CardPayment("1234567890"));
        chkt.placeOrder(750.0, new CashOnDelivery());
        chkt.placeOrder(650.0,new wallet());
    }
}