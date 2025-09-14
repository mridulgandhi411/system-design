package Singleton_Design_Pattern;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

@SpringBootApplication
public class Client {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, IOException, ClassNotFoundException, CloneNotSupportedException {
        //When you want to create only ONE instance of a class
        //irrespective of how many clients are trying to access it.
        //4 ways to implement it all have pros and cons. last one is best

        Employee_Eager_Initialization employee = Employee_Eager_Initialization.getEmployee("1.2.3");
        System.out.println(Employee_Eager_Initialization.getIp());
        System.out.println(employee.hashCode());
        Employee_Eager_Initialization employee2 = Employee_Eager_Initialization.getEmployee("2.3.4");
        System.out.println(Employee_Eager_Initialization.getIp());
        System.out.println(employee2.hashCode());
        System.out.println("------------------------------------");
        Employee_Lazy_Initialization employee3 = Employee_Lazy_Initialization.getEmployee("1.2.3");
        System.out.println(Employee_Lazy_Initialization.getIp());
        System.out.println(employee3.hashCode());
        Employee_Lazy_Initialization employee4 = Employee_Lazy_Initialization.getEmployee("2.3.4");
        System.out.println(Employee_Lazy_Initialization.getIp());
        System.out.println(employee4.hashCode());
        System.out.println("----------------------------------");
        //3 ways to break singleton pattern
        //1.Reflection API
        Employee_Lazy_Initialization emp = Employee_Lazy_Initialization.getEmployee("123");;
        System.out.println(emp.hashCode());
        Constructor<Employee_Lazy_Initialization> constructor = Employee_Lazy_Initialization.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        Employee_Lazy_Initialization emp2 = constructor.newInstance();
        System.out.println(emp2.hashCode());
        //solution - a) throw exception from inside constructor if object already exists b) use enum
        System.out.println("----------------------------");
        //2. Serialization & deserialization
        Employee_Double_Locking emp3 = Employee_Double_Locking.getEmployee();
        System.out.println(emp3.hashCode());
        //serialize
        ObjectOutput out = new ObjectOutputStream(new FileOutputStream("filename.txt"));
        out.writeObject(emp3);
        out.close();

        //deserialize
        ObjectInput in = new ObjectInputStream(new FileInputStream("filename.txt"));
        Employee_Double_Locking emp4 = (Employee_Double_Locking) in.readObject();
        in.close();
        System.out.println(emp4.hashCode());
        //solution? use method readResolve() in singleton class

        //3. Cloning
        Employee_Double_Locking emp5 = (Employee_Double_Locking) Employee_Double_Locking.getEmployee().clone();
        System.out.println(emp5.hashCode());


    }
}
