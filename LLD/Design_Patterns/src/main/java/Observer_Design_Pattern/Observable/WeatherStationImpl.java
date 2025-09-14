package Observer_Design_Pattern.Observable;

import Observer_Design_Pattern.Observer.Observer;
import Observer_Design_Pattern.model.Weather;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class WeatherStationImpl implements WeatherStation {

    private final List<Observer> observers;
    private Weather weather;

    public WeatherStationImpl() {
        this.weather = null;
        this.observers = new ArrayList<>();
    }

    @Override
    public void addObserver(Observer observer) {
        this.observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        this.observers.remove(observer);
    }

    @Override
    public void notifySubscribers() {
        for(Observer observer : observers) {
            observer.update();
        }
        log.info("Notified all subscribers");
    }

    @Override
    public void setWeather(Weather weather) {
         this.weather = weather;
         notifySubscribers();
    }

    @Override
    public Weather getWeather() {
        return this.weather;
    }
}
