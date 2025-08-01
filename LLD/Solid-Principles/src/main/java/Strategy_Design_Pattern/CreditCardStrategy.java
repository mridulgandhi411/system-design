package Strategy_Design_Pattern;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CreditCardStrategy implements PaymentStrategy{

    private String name;
    private String cardNumber;
    private String cvv;
    private String dateOfExpiry;

    @Override
    public void pay(int amount) {
        System.out.println(amount + " Rs Paid via Credit Card");
    }
}
