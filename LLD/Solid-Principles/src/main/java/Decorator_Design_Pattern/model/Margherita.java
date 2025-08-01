package Decorator_Design_Pattern.model;

public class Margherita implements BasePizza{
    @Override
    public String getDescription() {
        return "Margherita Pizza";
    }

    @Override
    public int getCost() {
        return 100;
    }
}
