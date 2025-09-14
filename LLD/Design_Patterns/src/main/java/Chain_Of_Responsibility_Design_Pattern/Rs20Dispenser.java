package Chain_Of_Responsibility_Design_Pattern;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Rs20Dispenser implements DispenseChain{

    DispenseChain chain;

    public Rs20Dispenser(DispenseChain next) {
        this.chain = next;
    }

    @Override
    public void dispense(Currency currency) {
        int amount = currency.getAmount();
        int notes = amount/20;
        int remainder = amount % 20;
        if(notes > 0) {
            log.info("Dispensed {} 20 Rs Notes", notes);
        }
        if(remainder!=0 & this.chain!=null) {
            this.chain.dispense(new Currency(remainder));
        }
    }
}
