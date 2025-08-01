package Strategy_Design_Pattern;

import Solid_Principles.SolidPrinciplesApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        SpringApplication.run(SolidPrinciplesApplication.class, args);
        //Behavioural Design Pattern
        //Strategy design pattern is used when we have multiple algorithms for a specific task
        // & client decides the actual implementation to be used during runtime.

        Item i1 = new Item("Iphone", 50);
        Item i2 = new Item("Macbook", 100);
        Item i3 = new Item("Television", 200);

        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.addItem(i1);
        shoppingCart.addItem(i2);
        shoppingCart.addItem(i3);

        shoppingCart.makePayment(new CreditCardStrategy("Mridul","123","088","02/12/2027"));
        shoppingCart.removeItem(i2);
        shoppingCart.makePayment(new UPIStrategy("8447@ptaxis"));
    }
}
