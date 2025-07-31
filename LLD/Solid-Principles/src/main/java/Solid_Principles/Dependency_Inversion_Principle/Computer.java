package Solid_Principles.Dependency_Inversion_Principle;

public class Computer {
    private KeyBoard keyBoard;
    private  Mouse mouse;

    public Computer() {
        //Violates Dependency inversion principle
        // as we are using concrete classes instead of interfaces
        //It'll be difficult to accommodate changes if a new request comes for Bluetooth Keyboard and Mouse
        this.keyBoard = new WiredKeyboard();
        this.mouse = new WiredMouse();
    }

    //Good Example
    public Computer(KeyBoard keyBoard, Mouse mouse) {
        this.keyBoard = keyBoard;
        this.mouse = mouse;
    }
}
