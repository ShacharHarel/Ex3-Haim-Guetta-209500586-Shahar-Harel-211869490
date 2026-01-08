// Haim Guetta- 209500585  ,Shahar Harel-211869490

package assig3_2;

public class GamePlay {
    boolean coin_available_;
    int rounds_counter_;

    public synchronized void makeCoinAvail(boolean val){
        coin_available_ = val;
        if(coin_available_) notifyAll();
    }
    public synchronized boolean flipCoin() {
        while (!coin_available_) {
            System.out.println(Thread.currentThread().getName() + " is waiting for coin");
            try {
                wait();
            } catch (InterruptedException e) {
            }
        }
        System.out.println(Thread.currentThread().getName() + " got coin");
        coin_available_ = false;
        boolean result= Math.random() < 0.5;
        rounds_counter_++;
        coin_available_=true;
        notifyAll();
        return result;
    }
    public synchronized int getNumberOfRounds(){
        return rounds_counter_;
    }



}
