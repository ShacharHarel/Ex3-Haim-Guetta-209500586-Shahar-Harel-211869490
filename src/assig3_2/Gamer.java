// Haim Guetta- 209500585  ,Shahar Harel-211869490

package assig3_2;

public class Gamer {
    int goodFlipsCounter;
    GamePlay gamePlay;

    public Gamer(GamePlay gamePlay){
        this.gamePlay = gamePlay;
    }

    public void play(){
        while (!Thread.currentThread().isInterrupted()&& this.gamePlay.getNumberOfRounds()<10){
            if(gamePlay.flipCoin()) goodFlipsCounter++;
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }

        }

    }
    public synchronized int getScore(){
        return goodFlipsCounter;
    }
}
