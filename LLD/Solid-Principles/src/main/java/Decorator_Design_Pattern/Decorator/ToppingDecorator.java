package Decorator_Design_Pattern.Decorator;

import Decorator_Design_Pattern.model.BasePizza;

public abstract class ToppingDecorator implements BasePizza {

    protected BasePizza basePizza;

    public ToppingDecorator(BasePizza basePizza) {
        this.basePizza = basePizza;
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription();
    }

    @Override
    public int getCost() {
        return this.basePizza.getCost();
    }
}
