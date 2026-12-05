package javaMultiThreading;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadLocalRandom;

/*
 * Problem 4: Running Race using CountDownLatch
 *
 * Simulate a race between 5 runners, each running in its own thread.
 *  - No runner may start before the referee fires the starting gun.
 *    Use a CountDownLatch with count 1 as the start signal.
 *  - The referee must wait until every runner has crossed the finish line
 *    before announcing results. Use a CountDownLatch with count 5.
 *  - Each runner takes a random time between 200 and 1000 ms.
 *  - Store the finishing order in a thread-safe list and print the podium.
 */
public class RaceWithCountDownLatch {

    public static void main(String[] args) throws InterruptedException {
        String[] runnerNames = {"Arun", "Bala", "Charan", "Divya", "Esha"};
        CountDownLatch startingGun = new CountDownLatch(1);
        CountDownLatch finishLine = new CountDownLatch(runnerNames.length);
        List<String> finishingOrder = Collections.synchronizedList(new ArrayList<>());

        // Create one thread per runner; each waits for the starting gun
        for (String runnerName : runnerNames) {
            new Thread(() -> {
                try {
                    System.out.println(runnerName + " is ready at the start line");
                    startingGun.await();

                    // Simulate the running time
                    long runningTime = ThreadLocalRandom.current().nextLong(200, 1001);
                    Thread.sleep(runningTime);

                    finishingOrder.add(runnerName + " (" + runningTime + " ms)");
                    System.out.println(runnerName + " finished!");
                } catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                } finally {
                    // Always count down, even if the runner was interrupted
                    finishLine.countDown();
                }
            }, runnerName).start();
        }

        // Give runners a moment to line up, then fire the gun
        Thread.sleep(500);
        System.out.println("\nReferee: GO!\n");
        startingGun.countDown();

        // Wait until every runner has finished
        finishLine.await();

        // Announce the top three
        System.out.println("\n--- Podium ---");
        for (int position = 0; position < 3 && position < finishingOrder.size(); position++) {
            System.out.println((position + 1) + ". " + finishingOrder.get(position));
        }
    }
}