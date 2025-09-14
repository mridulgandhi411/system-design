package Abstract_Factory_Design_Pattern;

public class MacBookProFactory implements ComputerAbstractFactory{
    @Override
    public Computer assignLaptop() {
        return new MacbookPro();
    }
}
