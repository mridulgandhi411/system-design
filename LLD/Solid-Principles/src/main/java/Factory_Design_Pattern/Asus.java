package Factory_Design_Pattern;

import lombok.AllArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
public class Asus implements Computer{
    @Override
    public String getRAM() {
        return "16GB";
    }

    @Override
    public String getGPU() {
        return "RTX4050";
    }

    @Override
    public String toString() {
        return "Asus ";
    }
}
