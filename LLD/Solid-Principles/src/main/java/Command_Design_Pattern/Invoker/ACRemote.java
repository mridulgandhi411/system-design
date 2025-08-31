package Command_Design_Pattern.Invoker;

import Command_Design_Pattern.Command.Command;
import lombok.Setter;

import java.util.Stack;

public class ACRemote {

    @Setter
    private Command command;
    private Command lastCommand;

    //for Undo value functionality
    private Stack<Command> commandHistory = new Stack<>();

    public ACRemote() {

    }

    public void pressButton() {
        this.command.execute();
        commandHistory.add(this.command);
    }

    public void undo() {
        if(!commandHistory.empty()) {
            Command lastCommand = commandHistory.pop();
            this.lastCommand = lastCommand;
            lastCommand.undo();
        }
    }

    public void redo() {
        this.lastCommand.execute();
    }
}
