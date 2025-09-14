package Solid_Principles.Liskov_Substitution_Principle.Good_Example_LSP.ElectricCarsImpl;

import Solid_Principles.Liskov_Substitution_Principle.Good_Example_LSP.ElectricCars;

public class Tesla implements ElectricCars {
    @Override
    public void accelerate() {
        System.out.println("increased speed");
    }
}
