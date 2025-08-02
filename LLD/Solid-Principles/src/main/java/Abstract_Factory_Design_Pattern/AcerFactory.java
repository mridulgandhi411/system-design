package Abstract_Factory_Design_Pattern;

public class AcerFactory implements ComputerAbstractFactory{
    @Override
    public Computer assignLaptop() {
        return new Acer();
    }
}
