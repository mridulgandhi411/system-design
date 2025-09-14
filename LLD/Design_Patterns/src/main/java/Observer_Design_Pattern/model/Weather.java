package Observer_Design_Pattern.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Weather {
    private int temperature;
    private String type;
}
