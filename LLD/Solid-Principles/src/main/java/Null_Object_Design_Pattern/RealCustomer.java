package Null_Object_Design_Pattern;

public class RealCustomer implements Customer{

    String name;

    public RealCustomer(String name) {
        this.name = name;
    }

    @Override
    public String getCustomerName() {
        return this.name;
    }
}
