package Abstract_Factory_Design_Pattern;

public class ComputerFactory {
    //Consumer class that provides entry point for the client
    public static Computer getComputer(ComputerAbstractFactory computerAbstractFactory) {
        return computerAbstractFactory.assignLaptop();
    }
}
