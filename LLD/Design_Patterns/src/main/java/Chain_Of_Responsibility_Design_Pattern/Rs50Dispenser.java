package Chain_Of_Responsibility_Design_Pattern;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Rs50Dispenser implements DispenseChain{

    DispenseChain chain;

    public Rs50Dispenser(DispenseChain chain) {
        this.chain = chain;
    }

    @Override
    public void dispense(Currency currency) {
        int amount = currency.getAmount();
        int notes = amount/50;
        int remainder = amount % 50;
        if(notes > 0) {
            log.info("Dispensed {} 50 Rs Notes", notes);
        }
        if(remainder!=0 && this.chain !=null) {
            this.chain.dispense(new Currency(remainder));
        }
    }
}
