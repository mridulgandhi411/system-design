package Factory_Design_Pattern;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Data
@Slf4j
public class Employee {

    int totalExp;
    String name;

    public void AssignLaptop() {
        if(this.totalExp > 0 && this.totalExp <=2) {
            log.info(ComputerFactory.getComputer("ACER") + "Assigned to: " + this.name);
        } else if(this.totalExp < 5) {
            log.info(ComputerFactory.getComputer("ASUS") + "Assigned to: " + this.name);
        } else {
            log.info(ComputerFactory.getComputer("MACBOOKPRO") + "Assigned to: " + this.name);
        }
    }
}
