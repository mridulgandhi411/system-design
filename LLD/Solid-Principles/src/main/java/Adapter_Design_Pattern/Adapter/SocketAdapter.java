package Adapter_Design_Pattern.Adapter;

import Adapter_Design_Pattern.model.Volt;

public interface SocketAdapter {
    Volt get3Volt();
    Volt get12Volt();
}
