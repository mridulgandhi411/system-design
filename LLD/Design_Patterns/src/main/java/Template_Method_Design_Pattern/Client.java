package Template_Method_Design_Pattern;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        //When you want all classes to follow specific steps in certain order
        //but also want them to give them flexibility to have their own
        //implementations of those steps.

        PaymentFlow pf = new PayToFriend();
        pf.sendMoney();
    }
}
