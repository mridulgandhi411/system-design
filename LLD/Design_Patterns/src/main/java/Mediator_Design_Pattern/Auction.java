package Mediator_Design_Pattern;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Auction implements AuctionMediator{

    List<Colleague> bidders = new ArrayList<>();

    @Override
    public void addBidder(Colleague bidder) {
        bidders.add(bidder);
    }

    @Override
    public void placeBid(Colleague bidder, int amount) {
        for(Colleague colleague: bidders) {
            if(!Objects.equals(bidder.getName(), colleague.getName())) {
                colleague.receiveBidInfo(bidder.getName(), amount);
            }
        }
    }
}
