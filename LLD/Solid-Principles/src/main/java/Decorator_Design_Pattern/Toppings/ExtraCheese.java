package Decorator_Design_Pattern.Toppings;

import Decorator_Design_Pattern.Decorator.ToppingDecorator;
import Decorator_Design_Pattern.model.BasePizza;

public class ExtraCheese extends ToppingDecorator {

    public ExtraCheese(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return this.basePizza.getDescription() + " + Extra Cheese";
    }

    @Override
    public int getCost() {
        return this.basePizza.getCost() + 10;
    }
}
