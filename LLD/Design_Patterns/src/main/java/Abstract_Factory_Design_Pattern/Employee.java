package Abstract_Factory_Design_Pattern;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Data
@Slf4j
public class Employee {

    int totalExp;
    String name;

    public void assignLaptop() {
        if(this.totalExp > 0 && this.totalExp <=2) {
            log.info("{} Assigned to {}", ComputerFactory.getComputer(new AcerFactory()), this.name);
        } else if (this.totalExp < 5) {
            log.info("{} Assigned to {}", ComputerFactory.getComputer(new AsusFactory()), this.name);
        } else {
            log.info("{} Assigned to {}", ComputerFactory.getComputer(new MacBookProFactory()), this.name);
        }
    }
}
