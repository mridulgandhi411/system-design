package Observer_Design_Pattern.Observer;

import Observer_Design_Pattern.Observable.WeatherStation;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MobileAppObserver implements Observer {

    WeatherStation weatherStation;

    public MobileAppObserver(WeatherStation weatherStation) {
        this.weatherStation = weatherStation;
    }

    @Override
    public void update() {
        log.info("Got new Notification: Temperature changed to: {}", this.weatherStation.getWeather().getTemperature());
        log.info("Current Weather Type {}", this.weatherStation.getWeather().getType());
    }
}
