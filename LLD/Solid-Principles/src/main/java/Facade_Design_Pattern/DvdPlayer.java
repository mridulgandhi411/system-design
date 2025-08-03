package Facade_Design_Pattern;

public class DvdPlayer {
    public void turnOn() {
        System.out.println("Turning On the DvD Player");
    }

    public void turnOff() {
        System.out.println("Turning Off the DvD Player");
    }

    public void playMovie(String movieName) {
        System.out.println("Now Playing: " + movieName);
    }
}
