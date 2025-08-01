package Observer_Design_Pattern.Observer;

import Observer_Design_Pattern.Observable.WeatherStation;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PublicScreenObserver implements Observer {

    private final WeatherStation weatherStation;

    public PublicScreenObserver(WeatherStation weatherStation) {
        this.weatherStation = weatherStation;
    }

    @Override
    public void update() {
        log.info("Welcome to Public Screen");
        log.info("Its {} today, Outside temperature is: {}",
                this.weatherStation.getWeather().getType(),
                this.weatherStation.getWeather().getTemperature());
    }
}
