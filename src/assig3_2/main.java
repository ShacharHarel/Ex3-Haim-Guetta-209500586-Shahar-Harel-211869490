// Haim Guetta- 209500585  ,Shahar Harel-211869490

package assig3_2;

public class main {
    public static void main(String[]args){
        GamePlay gamePlay = new GamePlay();
        Gamer gamer1 = new Gamer(gamePlay);

        Thread t1= new Thread(gamer1::play, "gamer-1");
        Thread t2= new Thread(gamer1::play, "gamer-2");

        Judge judge = new Judge(gamePlay, 10, t1, t2);
        Thread judgeThread = new Thread(judge, "judge");
        t1.start();
        t2.start();
        judgeThread.start();

        try{
            t1.join();
            t2.join();
            judgeThread.join();
        }
        catch (InterruptedException e){
         Thread.currentThread().interrupt();
        }
        System.out.println("Game over");
        System.out.println("Gamer 1 score: "+gamer1.getScore());
        System.out.println("Gamer 2 score: "+(10-gamer1.getScore()));
    }
}
