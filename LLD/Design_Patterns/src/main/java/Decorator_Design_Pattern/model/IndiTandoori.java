package Decorator_Design_Pattern.model;

public class IndiTandoori implements BasePizza{
    @Override
    public String getDescription() {
        return "Indi Tandoori";
    }

    @Override
    public int getCost() {
        return 200;
    }
}
