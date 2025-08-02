package Factory_Design_Pattern;

public class ComputerFactory {

    public static Computer getComputer(String type) {
        if("Asus".equalsIgnoreCase(type)) {
            return new Asus();
        } else if("Acer".equalsIgnoreCase(type)) {
            return new Acer();
        } else {
            return new MacbookPro();
        }
    }
}
