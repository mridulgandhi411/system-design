package Command_Design_Pattern.Command;

import Command_Design_Pattern.Receiver.AC;

public class TurnAcOnCommand implements Command{

    private AC ac;

    public TurnAcOnCommand(AC ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.turnOnAc();
    }

    @Override
    public void undo() {
        ac.turnOffAc();
    }
}
