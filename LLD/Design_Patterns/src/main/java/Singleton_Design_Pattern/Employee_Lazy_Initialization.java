package Singleton_Design_Pattern;

public class Employee_Lazy_Initialization {
    private static String ipAddress;
    private static Employee_Lazy_Initialization emp;

    private Employee_Lazy_Initialization() {
        setIpAddress("4.5.6");
    }

    private static void setIpAddress(String ip) {
        ipAddress = ip;
    }

    public static String getIp() {
        return ipAddress;
    }

    public static Employee_Lazy_Initialization getEmployee(String ip) {
        if(emp == null) {
            emp = new Employee_Lazy_Initialization();
        }
        setIpAddress(ip);
        return emp;
    }

    //cons- Thread safety: if 2 or more threads come to access getEmployee at the same time.
    //it is possible for them to go inside line 17 condition and create 2 separate instances which is wrong.
    //Solution? Thread safety/synchronized block as shown below
    // public static synchronized Employee getEmployee(){}
    //using synchronized at method level allows one thread to acquire lock on the class object, other threads have to
    //wait until the lock is released.
    //issue? what if 100 threads come, 99 have to wait - lot of application performance impact
    //Solution? double locking.
}
