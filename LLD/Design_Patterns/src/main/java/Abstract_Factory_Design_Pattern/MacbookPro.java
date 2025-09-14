package Abstract_Factory_Design_Pattern;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class MacbookPro implements Computer {
    @Override
    public String getRAM() {
        return "16GB";
    }

    @Override
    public String getGPU() {
        return "M4";
    }

    @Override
    public String toString() {
        return "MacbookPro ";
    }
}
