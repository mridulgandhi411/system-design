package Memento_OR_Snapshot_Design_Pattern;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class ShapeOriginator {
    private CareTaker careTaker;
    private String height;
    private String width;

    public ShapeOriginator(CareTaker careTaker) {
        this.careTaker = careTaker;
    }

    //Originator exposes methods to create and restore memento
    public void createMemento() {
        Memento memento = new Memento(this.height, this.width);
        this.careTaker.addMemento(memento);
    }

    public void restoreMemento(Memento mem) {
        this.height = mem.getHeight();
        this.width = mem.getWidth();
    }
}
