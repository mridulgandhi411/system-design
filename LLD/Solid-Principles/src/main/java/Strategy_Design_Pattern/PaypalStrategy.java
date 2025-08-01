package Strategy_Design_Pattern;

public class PaypalStrategy implements PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Paid via paypal");
    }
}
