package Singleton_Design_Pattern;

public class Employee_Eager_Initialization {

    private static String ipAddress;
    //instance is created when class is loaded.
    private static final Employee_Eager_Initialization emp = new Employee_Eager_Initialization();

    private Employee_Eager_Initialization() {
        setIpAddress("4.5.6");
    }

    private static void setIpAddress(String ip) {
        ipAddress = ip;
    }

    public static String getIp() {
        return ipAddress;
    }

    public static Employee_Eager_Initialization getEmployee(String ip) {
        setIpAddress(ip);
        return emp;
    }

    //cons- what if our system don't need this object at all & getEmployee is never called?
    //we are instantiating it unnecessarily when the class is loaded
    //Solution? - LazyInitialization
}
