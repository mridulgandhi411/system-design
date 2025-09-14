package Solid_Principles.Liskov_Substitution_Principle.Good_Example_LSP;

import Solid_Principles.Liskov_Substitution_Principle.Bad_Example_LSP.Car;

public interface EngineCars extends Car {
    public void turnOnEngine();
}
