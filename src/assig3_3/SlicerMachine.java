// Haim Guetta- 209500585  ,Shahar Harel-211869490

package assig3_3;

public class SlicerMachine {
    private int cucumbers = 0;
    private int tomatoes = 0;
    private int onions = 0;

    private int preparedSalads = 0;
    private final int targetSalads;
    private boolean done = false;

    public SlicerMachine(int targetSalads) {
        this.targetSalads = targetSalads;
    }

    public synchronized void addOneCucumber() {
        while (!done && cucumbers == 5) {
            try { wait(); } catch (InterruptedException e) { return; }
        }
        if (done) return;
        cucumbers++;
        notifyAll();
    }

    public synchronized void addOneTomato() {
        while (!done && tomatoes == 3) {
            try { wait(); } catch (InterruptedException e) { return; }
        }
        if (done) return;
        tomatoes++;
        notifyAll();
    }

    public synchronized void addOneOnion() {
        while (!done && onions == 1) {
            try { wait(); } catch (InterruptedException e) { return; }
        }
        if (done) return;
        onions++;
        notifyAll();
    }

    public synchronized void sliceVegetables() {
        while (!done && (cucumbers < 5 || tomatoes < 3 || onions < 1)) {
            try { wait(); } catch (InterruptedException e) { return; }
        }
        if (done) return;

        preparedSalads++;
        cucumbers = 0;
        tomatoes = 0;
        onions = 0;

        if (preparedSalads == targetSalads) {
            done = true;
        }
        notifyAll();
    }

    public synchronized int getNumOfPreparedSalads() {
        return preparedSalads;
    }

    public synchronized boolean isDone() {
        return done;
    }
}
