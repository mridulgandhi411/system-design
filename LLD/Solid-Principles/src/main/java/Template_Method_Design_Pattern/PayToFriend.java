package Template_Method_Design_Pattern;

public class PayToFriend extends PaymentFlow{
    @Override
    public void validateRequest() {
        System.out.println("Validating Request");
    }

    @Override
    public void calculateCost() {
        System.out.println("Calculating Cost");
    }

    @Override
    public void debitAmount() {
        System.out.println("Debiting the Amount");
    }

    @Override
    public void creditAmount() {
        System.out.println("Crediting the amount");
    }
}
