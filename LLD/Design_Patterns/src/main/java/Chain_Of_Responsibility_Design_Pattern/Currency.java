package Chain_Of_Responsibility_Design_Pattern;

public class Currency {

    private final int amount;

    public Currency(int amount) {
        this.amount = amount;
    }

    public int getAmount() {
        return this.amount;
    }
}
