package Adapter_Design_Pattern.Adaptee;

import Adapter_Design_Pattern.model.Volt;

public class Socket {
    public Volt get120V() {
        return new Volt(120);
    }
}
