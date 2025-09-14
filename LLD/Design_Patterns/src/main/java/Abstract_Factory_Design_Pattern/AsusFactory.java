package Abstract_Factory_Design_Pattern;

public class AsusFactory implements ComputerAbstractFactory{
    @Override
    public Computer assignLaptop() {
        return new Asus();
    }
}
