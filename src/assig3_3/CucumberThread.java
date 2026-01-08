// Haim Guetta- 209500585  ,Shahar Harel-211869490

package assig3_3;

public class CucumberThread extends Thread {
    private final SlicerMachine slicerMachine;
    public CucumberThread(SlicerMachine slicerMachine){
        this.slicerMachine = slicerMachine;
    }
    @Override
    public void run() {
        while (!slicerMachine.isDone()){
            slicerMachine.addOneCucumber();
            System.out.println("adding one cucumber to the machine");
        }
    }
}
