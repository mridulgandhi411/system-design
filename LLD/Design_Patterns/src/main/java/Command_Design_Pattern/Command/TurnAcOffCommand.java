package Command_Design_Pattern.Command;

import Command_Design_Pattern.Receiver.AC;

public class TurnAcOffCommand implements Command{

    private AC ac;

    public TurnAcOffCommand(AC ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.turnOffAc();
    }

    @Override
    public void undo() {
        ac.turnOnAc();
    }
}
