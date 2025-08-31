package Mediator_Design_Pattern;

public class Bidder implements Colleague{

    private final String name;
    private final AuctionMediator auctionMediator;

    public Bidder(String name, AuctionMediator am) {
        this.name = name;
        this.auctionMediator = am;
        this.auctionMediator.addBidder(this);
    }

    @Override
    public void placeBid(int amount) {
        auctionMediator.placeBid(this, amount);
    }

    @Override
    public void receiveBidInfo(String name, int amount) {
        System.out.println("Hello " + this.name  + ", " + name + " placed bid of amount: " + amount);
    }

    @Override
    public String getName() {
        return this.name;
    }
}
