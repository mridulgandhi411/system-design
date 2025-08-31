package Command_Design_Pattern;

import Command_Design_Pattern.Command.DecTempCommand;
import Command_Design_Pattern.Command.IncreaseTempCommand;
import Command_Design_Pattern.Command.TurnAcOffCommand;
import Command_Design_Pattern.Command.TurnAcOnCommand;
import Command_Design_Pattern.Invoker.ACRemote;
import Command_Design_Pattern.Receiver.AC;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        //separates the logic of invoker, receiver and command.
        AC ac = new AC();
        ACRemote remote = new ACRemote();
        remote.setCommand(new TurnAcOnCommand(ac));
        remote.pressButton();
        remote.setCommand(new IncreaseTempCommand(ac));
        remote.pressButton();
        remote.pressButton();
        remote.pressButton();
        remote.pressButton();
        remote.undo();
        remote.redo();
        remote.setCommand(new DecTempCommand(ac));
        remote.pressButton();
        remote.setCommand(new TurnAcOffCommand(ac));
        remote.pressButton();
    }
}
