package Adapter_Design_Pattern;

import Adapter_Design_Pattern.Adaptee.Socket;
import Adapter_Design_Pattern.Adapter.SocketAdapter;
import Adapter_Design_Pattern.Adapter.SocketAdapterImpl;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        //Structural Design Pattern
        SocketAdapter socketAdapter = new SocketAdapterImpl(new Socket());
        System.out.println(socketAdapter.get3Volt());
        System.out.println(socketAdapter.get12Volt());
    }
}
