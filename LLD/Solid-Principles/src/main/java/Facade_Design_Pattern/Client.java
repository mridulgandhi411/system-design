package Facade_Design_Pattern;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        //Structural Design Pattern
        /*
        “The Facade Design Pattern provides a high-level interface that hides the complexities of one or more subsystems.
        It allows clients to interact with a simplified interface instead of dealing with multiple classes and their interdependencies directly.
        This makes the system easier to use and promotes loose coupling between clients and the subsystem.”
         */

        //Without Using Facade Layer
        //Client have to take care of all such operations below - which is not good
        Projector projector = new Projector();
        DvdPlayer dvdPlayer = new DvdPlayer();
        Lights lights = new Lights();
        SoundSystem soundSystem = new SoundSystem();

        lights.dim("30");
        projector.turnOn();
        dvdPlayer.turnOn();
        dvdPlayer.playMovie("Matrix");
        soundSystem.increaseVolume();

        System.out.println("--------------------------------------------");

        //With Facade Layer
        HomeTheatreFacade homeTheatreFacade = new HomeTheatreFacade(projector, dvdPlayer, lights, soundSystem);
        homeTheatreFacade.watchMovie("Kesari");
        homeTheatreFacade.endMovie();
    }
}
