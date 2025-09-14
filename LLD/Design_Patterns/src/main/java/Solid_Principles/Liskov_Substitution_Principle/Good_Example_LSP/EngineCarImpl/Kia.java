package Solid_Principles.Liskov_Substitution_Principle.Good_Example_LSP.EngineCarImpl;

import Solid_Principles.Liskov_Substitution_Principle.Good_Example_LSP.EngineCars;

public class Kia implements EngineCars {
    @Override
    public void turnOnEngine() {
        System.out.println("Kia Engine is now on");
    }

    @Override
    public void accelerate() {
        System.out.println("Increased Speed");
    }
}
