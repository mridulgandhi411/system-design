package State_Design_Pattern;

public interface State {
    //all operations
    void turnOnTv(TVRemoteContext context);
    void turnOffTv(TVRemoteContext context);
    void increaseVolume();
    void changeChannel();
    String getStateName();
}
