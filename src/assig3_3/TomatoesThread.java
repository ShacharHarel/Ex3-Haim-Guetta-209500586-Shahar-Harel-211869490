// Haim Guetta- 209500585  ,Shahar Harel-211869490

package assig3_3;

public class TomatoesThread extends Thread{
    private final SlicerMachine slicerMachine;
    public TomatoesThread(SlicerMachine slicerMachine){
        this.slicerMachine = slicerMachine;
    }
    @Override
    public void run() {
        while (!slicerMachine.isDone()){
            slicerMachine.addOneTomato();
            System.out.println("adding one tomato to the machine");
        }
    }
}
