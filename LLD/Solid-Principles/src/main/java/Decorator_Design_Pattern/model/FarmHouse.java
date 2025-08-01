package Decorator_Design_Pattern.model;

public class FarmHouse implements BasePizza{
    @Override
    public String getDescription() {
        return "FarmHouse";
    }

    @Override
    public int getCost() {
        return 50;
    }
}
