package Singleton_Design_Pattern;

import java.io.Serial;
import java.io.Serializable;

public class Employee_Double_Locking implements Serializable, Cloneable {

    private static Employee_Double_Locking emp;

    private Employee_Double_Locking() {

    }

    //only synchronize the part where singleton object is initialized for first time.
    public static Employee_Double_Locking getEmployee() {
        //some code
        if(emp == null) {
            synchronized (Employee_Double_Locking.class) {
                if(emp == null) {
                    emp = new Employee_Double_Locking();
                }
            }
        }
        return emp;
    }


    @Serial
    protected Object readResolve() {
        return emp;
    }

//    @Override
//    public Employee_Double_Locking clone() {
//        try {
//            Employee_Double_Locking clone = (Employee_Double_Locking) super.clone();
//            // TODO: copy mutable state here, so the clone can't change the internals of the original
//            return clone;
//        } catch (CloneNotSupportedException e) {
//            throw new AssertionError();
//        }
//    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return emp;
    }

    //this also has its cons as these implementations of singleton can be by passed using reflection api etc.
}

