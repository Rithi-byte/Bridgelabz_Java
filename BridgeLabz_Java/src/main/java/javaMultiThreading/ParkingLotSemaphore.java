package javaMultiThreading;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/*
 * Problem 5: Parking Lot using Semaphore
 *
 * A parking lot has only 3 spaces, but 8 cars arrive at almost the same time.
 *  - Use a fair Semaphore with 3 permits to represent the free spaces.
 *  - Each car waits at most 2 seconds for a space (tryAcquire with timeout).
 *    If no space frees up in time, the car leaves without parking.
 *  - A parked car stays for a random time between 1 and 2.5 seconds,
 *    then leaves and frees its space.
 *  - Print when each car parks, leaves, or gives up, plus the free spaces left.
 *  - At the end, print how many cars parked and how many gave up.
 */
public class ParkingLotSemaphore {

    private static final int TOTAL_PARKING_SPACES = 3;
    private static final int TOTAL_CARS = 8;

    public static void main(String[] args) throws InterruptedException {
        // Fair semaphore: waiting cars get spaces in arrival order
        Semaphore parkingSpaces = new Semaphore(TOTAL_PARKING_SPACES, true);
        AtomicInteger parkedCarCount = new AtomicInteger();
        AtomicInteger gaveUpCarCount = new AtomicInteger();
        ExecutorService carThreads = Executors.newFixedThreadPool(TOTAL_CARS);

        for (int carNumber = 1; carNumber <= TOTAL_CARS; carNumber++) {
            String carName = "Car-" + carNumber;
            carThreads.submit(() -> {
                try {
                    System.out.println(carName + " arrived");

                    // Wait up to 2 seconds for a free space
                    if (parkingSpaces.tryAcquire(2, TimeUnit.SECONDS)) {
                        try {
                            parkedCarCount.incrementAndGet();
                            System.out.println(carName + " PARKED. Free spaces: " + parkingSpaces.availablePermits());

                            // Stay parked for a random time
                            Thread.sleep(ThreadLocalRandom.current().nextLong(1000, 2501));
                        } finally {
                            // Free the space when leaving
                            parkingSpaces.release();
                            System.out.println(carName + " left. Free spaces: " + parkingSpaces.availablePermits());
                        }
                    } else {
                        gaveUpCarCount.incrementAndGet();
                        System.out.println(carName + " waited too long and drove away");
                    }
                } catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        // Wait for every car to finish
        carThreads.shutdown();
        carThreads.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("\nCars parked: " + parkedCarCount.get());
        System.out.println("Cars that gave up: " + gaveUpCarCount.get());
    }
}
