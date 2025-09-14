package Factory_Design_Pattern;

import Solid_Principles.SolidPrinciplesApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        SpringApplication.run(SolidPrinciplesApplication.class, args);
        //Creational Design Pattern
        //When we have to make objects based on some conditions
        //When we have a superclass with multiple subclasses and based on input, we have to return obj of one of the subclass
        Employee employee1 = new Employee(3,"Sam");
        Employee employee2 = new Employee(4,"Mri");
        Employee employee3 = new Employee(8,"Archana");
        Employee employee4 = new Employee(1,"Aman");

        employee1.AssignLaptop();
        employee2.AssignLaptop();
        employee3.AssignLaptop();
        employee4.AssignLaptop();
    }
}
