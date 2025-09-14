package Observer_Design_Pattern.Observable;

import Observer_Design_Pattern.Observer.Observer;
import Observer_Design_Pattern.model.Weather;

public interface WeatherStation {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifySubscribers();
    void setWeather(Weather weather);
    Weather getWeather();
}
