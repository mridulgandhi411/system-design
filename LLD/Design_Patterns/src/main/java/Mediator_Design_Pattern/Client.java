package Mediator_Design_Pattern;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        //2 objects instead of talking directly to each other,
        //communicate via mediator eg Bidders in Online Auction System
        AuctionMediator auctionMediator = new Auction();

        Colleague bidder1 = new Bidder("Mridul", auctionMediator);
        Colleague bidder2 = new Bidder("PP", auctionMediator);
        Colleague bidder3 = new Bidder("Rhythm", auctionMediator);
        Colleague bidder4 = new Bidder("Sangeeta", auctionMediator);

        bidder2.placeBid(100);
        System.out.println("------------");
        bidder1.placeBid(500);
    }
}
