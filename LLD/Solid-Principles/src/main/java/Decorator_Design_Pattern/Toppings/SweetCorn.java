package Decorator_Design_Pattern.Toppings;

import Decorator_Design_Pattern.Decorator.ToppingDecorator;
import Decorator_Design_Pattern.model.BasePizza;

public class SweetCorn extends ToppingDecorator {

    public SweetCorn(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return this.basePizza.getDescription() + " + Sweet Corn";
    }

    @Override
    public int getCost() {
        return this.basePizza.getCost() + 30;
    }
}
