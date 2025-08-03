package State_Design_Pattern;

public class TvOnState implements State{
    @Override
    public void turnOnTv(TVRemoteContext context) {
        throw new UnsupportedOperationException("TV is already in On state");
    }

    @Override
    public void turnOffTv(TVRemoteContext context) {
        System.out.println("Turning the Tv off.....");
        context.setState(new TVOffState());
    }

    @Override
    public void increaseVolume() {
        System.out.println("Increasing Volume");
    }

    @Override
    public void changeChannel() {
        System.out.println("Changing the channel");
    }

    @Override
    public String getStateName() {
        return "TvOnState";
    }
}
