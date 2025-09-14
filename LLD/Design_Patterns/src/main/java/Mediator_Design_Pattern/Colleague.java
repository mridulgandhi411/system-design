package Mediator_Design_Pattern;

public interface Colleague {
    void placeBid(int amount);
    void receiveBidInfo(String name, int amount);
    String getName();
}
