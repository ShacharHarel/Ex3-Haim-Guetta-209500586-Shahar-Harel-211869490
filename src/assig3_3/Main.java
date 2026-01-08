// Haim Guetta- 209500585  ,Shahar Harel-211869490

package assig3_3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Please Type How Many Salads To Prepare:");
        int n = scanner.nextInt();

        System.out.println("Preparing " + n + " Salads...");

        SlicerMachine slicerMachine = new SlicerMachine(n);

        CucumberThread cucumberThread = new CucumberThread(slicerMachine);
        TomatoesThread tomatoesThread = new TomatoesThread(slicerMachine);
        OnionThread onionThread = new OnionThread(slicerMachine);
        SlicerThread slicerThread = new SlicerThread(slicerMachine);

        cucumberThread.start();
        tomatoesThread.start();
        onionThread.start();
        slicerThread.start();

        try {
            cucumberThread.join();
            tomatoesThread.join();
            onionThread.join();
            slicerThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Done");
        scanner.close();
    }
}
