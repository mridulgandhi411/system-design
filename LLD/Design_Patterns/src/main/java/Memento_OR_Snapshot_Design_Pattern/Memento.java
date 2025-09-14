package Memento_OR_Snapshot_Design_Pattern;

import lombok.Getter;

@Getter
public class Memento {
    private final String height;
    private final String width;

    public Memento(String height, String width) {
        this.height = height;
        this.width = width;
    }
}
