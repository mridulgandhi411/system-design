package Strategy_Design_Pattern;

public class UPIStrategy implements PaymentStrategy{

    private String upiId;

    public UPIStrategy(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(int amount) {
        System.out.println(amount + "Rs Paid via UPI with UPI Id: " + upiId);
    }
}
