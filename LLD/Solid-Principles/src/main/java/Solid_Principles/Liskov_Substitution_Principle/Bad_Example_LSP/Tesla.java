package Solid_Principles.Liskov_Substitution_Principle.Bad_Example_LSP;

public class Tesla implements Car{
    @Override
    public void turnOnEngine() {
        //We narrowed down the functionality of parent class. This breaks LSP.
        throw new AssertionError("EVs dont have engine");
    }

    @Override
    public void accelerate() {
        System.out.println("Speed Increased");
    }
}
