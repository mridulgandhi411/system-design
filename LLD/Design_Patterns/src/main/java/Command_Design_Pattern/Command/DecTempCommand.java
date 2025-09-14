package Command_Design_Pattern.Command;

import Command_Design_Pattern.Receiver.AC;

public class DecTempCommand implements Command{
    private AC ac;

    public DecTempCommand(AC ac) {
        this.ac = ac;
    }


    @Override
    public void execute() {
        ac.decreaseTemp();
    }

    @Override
    public void undo() {
        ac.increaseTemp();
    }
}
