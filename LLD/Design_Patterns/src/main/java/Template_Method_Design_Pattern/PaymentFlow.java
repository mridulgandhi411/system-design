package Template_Method_Design_Pattern;

public abstract class PaymentFlow {
    //methods all classes will override with thei own implementation
    public abstract void validateRequest();
    public abstract void calculateCost();
    public abstract void debitAmount();
    public abstract void creditAmount();

    //Template Method - same order will be followed
    //note that it is final - so it cant be inherited
    public final void sendMoney() {
        validateRequest();
        calculateCost();
        debitAmount();
        creditAmount();
    }
}
