package Observer_Design_Pattern;

import Observer_Design_Pattern.Observable.WeatherStation;
import Observer_Design_Pattern.Observable.WeatherStationImpl;
import Observer_Design_Pattern.Observer.MobileAppObserver;
import Observer_Design_Pattern.Observer.Observer;
import Observer_Design_Pattern.Observer.PublicScreenObserver;
import Observer_Design_Pattern.model.Weather;
import Solid_Principles.SolidPrinciplesApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        SpringApplication.run(SolidPrinciplesApplication.class, args);
        //Behavioural Design Pattern
        //defines one to many dependency bw objects. When one object (observable) changes state, all its dependents are notified automatically
        //Weather Station
        WeatherStation weatherStation = new WeatherStationImpl(); //observable

        Observer o1 = new MobileAppObserver(weatherStation);
        Observer o2 = new MobileAppObserver(weatherStation);
        Observer o3 = new PublicScreenObserver(weatherStation);

        weatherStation.addObserver(o1);
        weatherStation.addObserver(o2);
        weatherStation.addObserver(o3);

        weatherStation.setWeather(new Weather(35, "Sunny"));
        weatherStation.removeObserver(o2);
        weatherStation.setWeather(new Weather(22, "Rainy"));
    }
}
