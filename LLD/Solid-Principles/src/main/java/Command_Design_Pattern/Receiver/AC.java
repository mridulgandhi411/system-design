package Command_Design_Pattern.Receiver;

public class AC {

    private int currTemp;

    public AC () {
        currTemp = 18;
    }

    public void turnOnAc() {
        System.out.println("AC is turned ON....");
    }
    public void turnOffAc() {
        System.out.println("AC is turned OFF");
    }
    public void increaseTemp() {
        this.currTemp++;
        System.out.println("Temp set to :" + currTemp);
    }
    public void decreaseTemp() {
        if(this.currTemp-1 > 18) {
            this.currTemp--;
            System.out.println("Temp decreased to: " + currTemp);
        } else {
            System.out.println("Already at min temp");
        }
    }
}
