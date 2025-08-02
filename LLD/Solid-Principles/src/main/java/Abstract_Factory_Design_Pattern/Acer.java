package Abstract_Factory_Design_Pattern;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Acer implements Computer {
    @Override
    public String getRAM() {
        return "8GB";
    }

    @Override
    public String getGPU() {
        return "RTX3060";
    }

    @Override
    public String toString() {
        return "Acer ";
    }
}
