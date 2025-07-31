package Solid_Principles.Dependency_Inversion_Principle;

import Solid_Principles.SolidPrinciplesApplication;
import org.springframework.boot.SpringApplication;

public class Main {
    public static void main(String[] args) {
        SpringApplication.run(SolidPrinciplesApplication.class, args);
        Computer computer1 = new Computer(new BluetoothKeyboard(), new BluetoothMouse());
        Computer computer2 = new Computer(new WiredKeyboard(), new BluetoothMouse());
    }
}
