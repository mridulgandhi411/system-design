package Null_Object_Design_Pattern;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        CustomerFactory customerFactory = new CustomerFactory();
        Customer cs = customerFactory.printCustomerDetailsById(123);
        System.out.println(cs.getCustomerName());
    }
}
