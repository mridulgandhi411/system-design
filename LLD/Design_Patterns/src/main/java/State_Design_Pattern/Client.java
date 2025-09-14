package State_Design_Pattern;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        //Behavioral Design Pattern
        //Context class concept is important (not mentioned in course)

        TVRemoteContext context = new TVRemoteContext(new TVOffState());
        System.out.println("Current State:" + context.getCurrentState());
        context.turnOnTv(context);
        System.out.println("Current State:" + context.getCurrentState());
        context.increaseVolume();
        context.changeChannel();
        context.turnOffTv(context);
        System.out.println("Current State:" + context.getCurrentState());
    }
}
