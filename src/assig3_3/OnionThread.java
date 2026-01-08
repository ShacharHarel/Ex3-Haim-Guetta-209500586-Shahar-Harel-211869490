// Haim Guetta- 209500585  ,Shahar Harel-211869490

package assig3_3;

public class OnionThread extends Thread{
    private final SlicerMachine slicerMachine;
    public OnionThread(SlicerMachine slicerMachine){
        this.slicerMachine = slicerMachine;
    }
    @Override
    public void run() {
        while (!slicerMachine.isDone()){
            slicerMachine.addOneOnion();
            System.out.println("adding one onion to the machine");
        }
    }
}
