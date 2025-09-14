package Decorator_Design_Pattern;

import Decorator_Design_Pattern.Toppings.ExtraCheese;
import Decorator_Design_Pattern.Toppings.Mushroom;
import Decorator_Design_Pattern.Toppings.SweetCorn;
import Decorator_Design_Pattern.model.BasePizza;
import Decorator_Design_Pattern.model.Margherita;
import Solid_Principles.SolidPrinciplesApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        SpringApplication.run(SolidPrinciplesApplication.class, args);
        //Structural Design Pattern
        //To avoid class explosion
        //Used to add behaviour to an object dynamically during runtime,
        //without affecting other objects of the same class
        BasePizza bp = new SweetCorn(new ExtraCheese(new Mushroom(new ExtraCheese(new Margherita()))));
        System.out.println(bp.getDescription());
        System.out.println(bp.getCost());
    }
}
