package Facade_Design_Pattern;

public class HomeTheatreFacade {
    private final Projector projector;
    private final DvdPlayer dvdPlayer;
    private final Lights lights;
    private final SoundSystem soundSystem;

    public HomeTheatreFacade(Projector projector, DvdPlayer dvdPlayer, Lights lights, SoundSystem soundSystem) {
        this.projector = projector;
        this.dvdPlayer = dvdPlayer;
        this.lights = lights;
        this.soundSystem = soundSystem;
    }

    public void watchMovie(String movieName) {
        System.out.println("Welcome to the screening of " + movieName);
        lights.dim("30");
        projector.turnOn();
        dvdPlayer.turnOn();
        dvdPlayer.playMovie(movieName);
        soundSystem.increaseVolume();
    }

    public void endMovie() {
        System.out.println("Movie Finished. Hope you enjoyed");
        dvdPlayer.turnOff();
        projector.turnOff();
        lights.dim("100");
    }
}
