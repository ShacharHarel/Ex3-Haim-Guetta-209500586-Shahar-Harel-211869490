// Haim Guetta- 209500585  ,Shahar Harel-211869490

package assig3_2;

public class Judge implements Runnable {
    private final GamePlay gamePlay;
    private final Thread gamer1;
    private final Thread gamer2;
    private final int maxRounds;

    public Judge(GamePlay gamePlay, int maxRounds, Thread gamer1, Thread gamer2){
        this.gamePlay = gamePlay;
        this.gamer1 = gamer1;
        this.gamer2 = gamer2;
        this.maxRounds = maxRounds;
    }
    @Override
    public void run() {
        gamePlay.makeCoinAvail(true);
        while (gamePlay.getNumberOfRounds()<maxRounds){
            try {
                Thread.sleep(50);
            }
            catch (InterruptedException e){
                break;
            }
        }
        gamer1.interrupt();
        gamer2.interrupt();
    }

}
