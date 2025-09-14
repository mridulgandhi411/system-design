package State_Design_Pattern;

public class TVRemoteContext implements State{
    //Yes, in the State Design Pattern, it is normal and encouraged for the Context class to expose the same methods as the State interface and delegate them to the current state.
    // This maintains encapsulation, makes the API clean for the client, and keeps state-specific logic hidden.

    private State currentState;

    public TVRemoteContext(State state) {
        this.currentState = state;
    }

    public void setState(State state) {
        this.currentState = state;
    }

    public String getCurrentState() {
        return this.currentState.getStateName();
    }

    @Override
    public void turnOnTv(TVRemoteContext context) {
        if(this.currentState.getStateName().equalsIgnoreCase("TVOffState")) {
            this.currentState.turnOnTv(this);
        } else {
            System.out.println("Tv already On");
        }
    }

    @Override
    public void turnOffTv(TVRemoteContext context) {
        if(this.currentState.getStateName().equalsIgnoreCase("TvOnState")) {
            this.currentState.turnOffTv(this);
        } else {
            System.out.println("Tv already Off");
        }
    }

    @Override
    public void increaseVolume() {
        this.currentState.increaseVolume();
    }

    @Override
    public void changeChannel() {
        this.currentState.changeChannel();
    }

    @Override
    public String getStateName() {
        return "Context";
    }
}
