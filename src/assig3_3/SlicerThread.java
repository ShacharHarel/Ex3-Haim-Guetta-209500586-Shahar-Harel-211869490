// Haim Guetta- 209500585  ,Shahar Harel-211869490

package assig3_3;

public class SlicerThread extends Thread{
    private final SlicerMachine slicerMachine;

    public SlicerThread(SlicerMachine slicerMachine){
        this.slicerMachine = slicerMachine;
    }

    public void run() {
        while (!slicerMachine.isDone()){
            slicerMachine.sliceVegetables();
            if (!slicerMachine.isDone()){
                System.out.println("== preparing one more salad ==");
            }
        }
    }

}
