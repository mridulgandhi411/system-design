package Solid_Principles.Liskov_Substitution_Principle.Bad_Example_LSP;

public class Kia implements Car{
    @Override
    public void turnOnEngine() {
        System.out.println("Motorcycle Engine is now on");
    }

    @Override
    public void accelerate() {
        System.out.println("Speed Increased");
    }
}
