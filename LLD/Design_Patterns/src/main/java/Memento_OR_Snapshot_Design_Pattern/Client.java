package Memento_OR_Snapshot_Design_Pattern;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        //Used to save and restore states of the object - like snapshots
        //consist of - Originator (whose state want to be stored), Memento - which holds the state, Caretaker- To maintain history of states(mementos)
        //Hides the imp from client
        CareTaker careTaker = new CareTaker();
        ShapeOriginator shapeOriginator = new ShapeOriginator(careTaker);
        shapeOriginator.setHeight("1");
        shapeOriginator.setWidth("2");
        shapeOriginator.createMemento();

        shapeOriginator.setHeight("4");
        shapeOriginator.setWidth("5");
        shapeOriginator.createMemento();

        System.out.println(shapeOriginator.getHeight());
        System.out.println(shapeOriginator.getWidth());
        System.out.println("-----------------------");
        shapeOriginator.setHeight("8");
        shapeOriginator.setWidth("9");

        System.out.println(shapeOriginator.getHeight());
        System.out.println(shapeOriginator.getWidth());
        System.out.println("-----------------------");

        Memento previousState = careTaker.undo();
        shapeOriginator.restoreMemento(previousState);

        System.out.println(shapeOriginator.getHeight());
        System.out.println(shapeOriginator.getWidth());

        System.out.println("-----------------------");

        Memento previousState2 = careTaker.undo();
        shapeOriginator.restoreMemento(previousState2);

        System.out.println(shapeOriginator.getHeight());
        System.out.println(shapeOriginator.getWidth());
    }
}
