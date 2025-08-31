package Memento_OR_Snapshot_Design_Pattern;

import java.util.ArrayList;
import java.util.List;

public class CareTaker {

    //Map can also be used with versioning like <snapshot_version, memento>
    private List<Memento> objectHistory = new ArrayList<>();

    public void addMemento(Memento memento) {
        this.objectHistory.add(memento);
    }

    public Memento undo() {
        if(!this.objectHistory.isEmpty()) {
            Memento lastMemento = this.objectHistory.getLast();
            this.objectHistory.removeLast();
            return lastMemento;
        }
        return null;
    }
}
