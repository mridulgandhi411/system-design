package Command_Design_Pattern.Command;

import Command_Design_Pattern.Receiver.AC;

public class IncreaseTempCommand implements Command{

    private AC ac;

    public IncreaseTempCommand(AC ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.increaseTemp();
    }

    @Override
    public void undo() {
        ac.decreaseTemp();
    }
}
