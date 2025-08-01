package Decorator_Design_Pattern.Toppings;

import Decorator_Design_Pattern.Decorator.ToppingDecorator;
import Decorator_Design_Pattern.model.BasePizza;

public class Mushroom extends ToppingDecorator {

    public Mushroom(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return this.basePizza.getDescription() + " + Mushroom";
    }

    @Override
    public int getCost() {
        return this.basePizza.getCost() + 20;
    }
}
