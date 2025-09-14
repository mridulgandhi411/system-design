package Strategy_Design_Pattern;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class ShoppingCart {
    private final List<Item> items;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        this.items.add(item);
        log.info("{} Added to the cart", item.getItemName());
    }

    public void removeItem(Item item) {
        this.items.remove(item);
    }

    public int calcTotalCartAmount() {
        int amount = 0;
        for(Item item : this.items) {
            amount += item.getPrice();
        }
        return amount;
    }

    public void makePayment(PaymentStrategy paymentStrategy) {
        log.info("Initiated Payment");
        paymentStrategy.pay(calcTotalCartAmount());
    }
}
