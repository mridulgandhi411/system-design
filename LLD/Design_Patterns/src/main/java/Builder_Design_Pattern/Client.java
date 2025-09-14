package Builder_Design_Pattern;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        //Creational Design Pattern
        /*
        -The Builder is a static nested class inside User.
        - Which one to use depends on the use case and how much control, clarity, and immutability you want.
         But including required fields in the Builder constructor and optional fields via setters is considered more robust and safer —
         preferred in interviews if you want to demonstrate awareness of clean, safe API design.
         */

        //With new Operator
        User user = new User.UserBuilder("Mridul",26)
                .setEmail("xyz@gmIL.com")
                .setPhoneNo("123")
                .setGirlfriendName("gfName")
                .build();

        System.out.println(user.getName());
        System.out.println(user.getAge());
        System.out.println(user.getEmail());
        System.out.println(user.getGirlfriendName());

        System.out.println("------------------------------");

        //Without new operator
        User user2 = User.builder("Sam", 25)
                .setEmail("sammy@gmail.com")
                .setPhoneNo("456")
                .setGirlfriendName("NOT FOUND")
                .build();

        System.out.println(user2.getName());
        System.out.println(user2.getGirlfriendName());
    }
}
