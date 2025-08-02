package Chain_Of_Responsibility_Design_Pattern;

import Solid_Principles.SolidPrinciplesApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        SpringApplication.run(SolidPrinciplesApplication.class, args);
        //Behavioral Design Pattern
        //When a request from client is passed to a chain of objects to process it
        //Then if the object can process it, it does, otherwise request is sent to the next object in the chain
        //ATM Dispense Machine with 50,20,10Rs Notes.
        DispenseChain dc = new Rs50Dispenser(new Rs20Dispenser(new Rs10Dispenser(null)));
        dc.dispense(new Currency(120));
        System.out.println("------------------------");
        DispenseChain dc2 = new Rs20Dispenser(new Rs50Dispenser(new Rs10Dispenser(null)));
        dc2.dispense(new Currency(50));


    }
}
