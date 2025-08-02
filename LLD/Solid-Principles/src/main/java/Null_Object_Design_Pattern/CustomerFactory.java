package Null_Object_Design_Pattern;

public class CustomerFactory {

    public Customer printCustomerDetailsById(int id) {
        if(id == 123) {
            return new RealCustomer("Mridul");
        } else {
            return new NullCustomer();
        }
    }
}
