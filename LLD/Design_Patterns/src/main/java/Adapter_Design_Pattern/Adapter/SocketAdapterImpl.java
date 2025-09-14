package Adapter_Design_Pattern.Adapter;

import Adapter_Design_Pattern.Adaptee.Socket;
import Adapter_Design_Pattern.model.Volt;

public class SocketAdapterImpl implements SocketAdapter{

    Socket socket;

    public SocketAdapterImpl(Socket socket) {
        this.socket = socket;
    }

    @Override
    public Volt get3Volt() {
        return new Volt(socket.get120V().getVolts()/40);
    }

    @Override
    public Volt get12Volt() {
        return new Volt(socket.get120V().getVolts()/10);
    }
}
