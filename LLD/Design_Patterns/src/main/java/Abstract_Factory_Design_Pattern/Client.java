package Abstract_Factory_Design_Pattern;

import Solid_Principles.SolidPrinciplesApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        SpringApplication.run(SolidPrinciplesApplication.class, args);
        //Creational Design Pattern
        //Factory of Factories
        //In factory pattern, we had to use if,else or switch statement to return subclass
        //In Abstract Factory, we get rid of that if-else and we create a factory for each subclass and categorize them
        //Hence abstract factory class will return the subclass based on the input factory class.

        Employee employee1 = new Employee(2, "Mridul");
        Employee employee2 = new Employee(4,"Kejriwal");
        Employee employee3 = new Employee(7,"Dogesh Bhai");
        Employee employee4 = new Employee(14,"Modiji");

        employee1.assignLaptop();
        employee2.assignLaptop();
        employee3.assignLaptop();
        employee4.assignLaptop();
    }
}
