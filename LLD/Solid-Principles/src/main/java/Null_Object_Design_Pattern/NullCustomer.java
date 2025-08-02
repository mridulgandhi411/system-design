package Null_Object_Design_Pattern;

public class NullCustomer implements Customer{
    @Override
    public String getCustomerName() {
        return "Invalid Customer";
    }
}
