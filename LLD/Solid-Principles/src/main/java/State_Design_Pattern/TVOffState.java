package State_Design_Pattern;

public class TVOffState implements State{
    @Override
    public void turnOnTv(TVRemoteContext context) {
        System.out.println("Turning on the TV......");
        context.setState(new TvOnState());
    }

    @Override
    public void turnOffTv(TVRemoteContext context) {
        throw new UnsupportedOperationException("TV is already in Off state");
    }

    @Override
    public void increaseVolume() {
        throw new UnsupportedOperationException("Please turn on the tv first");
    }

    @Override
    public void changeChannel() {
        throw new UnsupportedOperationException("Please turn on the tv first");
    }

    @Override
    public String getStateName() {
        return "TVOffState";
    }
}
