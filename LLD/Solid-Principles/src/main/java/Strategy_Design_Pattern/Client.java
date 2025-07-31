package Strategy_Design_Pattern;

import Solid_Principles.SolidPrinciplesApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        SpringApplication.run(SolidPrinciplesApplication.class, args);
        //Strategy design pattern is used when we have multiple algorithms for a specific task
        // & client decides the actual implementation to be used during runtime.
    }
}
