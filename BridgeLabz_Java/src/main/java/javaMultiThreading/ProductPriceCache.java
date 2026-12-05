package multithreading.advanced;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/*
 * Problem 3: Read-Heavy Price Cache using ReadWriteLock
 *
 * An online store keeps product prices in a shared cache. Prices are read
 * far more often than they are updated.
 *  - Use a ReentrantReadWriteLock so that many readers can read together,
 *    but a writer gets the cache all to itself.
 *  - Start 6 reader threads; each looks up a random product price 5 times.
 *  - Start 2 writer threads; each changes a random product price 3 times.
 *  - Print every read and write with the thread name, then the final prices.
 */
public class ProductPriceCache {

    private final Map<String, Integer> priceByProduct = new HashMap<>();
    private final ReentrantReadWriteLock cacheLock = new ReentrantReadWriteLock();

    // Many threads can hold the read lock at the same time
    public Integer getPrice(String productName) {
        cacheLock.readLock().lock();
        try {
            return priceByProduct.get(productName);
        } finally {
            cacheLock.readLock().unlock();
        }
    }

    // Only one thread can hold the write lock, and no reader can enter meanwhile
    public void updatePrice(String productName, int newPrice) {
        cacheLock.writeLock().lock();
        try {
            priceByProduct.put(productName, newPrice);
        } finally {
            cacheLock.writeLock().unlock();
        }
    }

    // Copies the whole cache under the read lock so the printout is consistent
    public Map<String, Integer> getSnapshot() {
        cacheLock.readLock().lock();
        try {
            return new HashMap<>(priceByProduct);
        } finally {
            cacheLock.readLock().unlock();
        }
    }

    // Sleeps without forcing callers to handle InterruptedException
    private static void pause(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ProductPriceCache priceCache = new ProductPriceCache();
        String[] productNames = {"Laptop", "Phone", "Tablet", "Watch"};

        // Fill the cache with starting prices
        priceCache.updatePrice("Laptop", 55000);
        priceCache.updatePrice("Phone", 20000);
        priceCache.updatePrice("Tablet", 30000);
        priceCache.updatePrice("Watch", 5000);

        List<Thread> workerThreads = new ArrayList<>();

        // Reader threads look up prices often
        for (int readerNumber = 1; readerNumber <= 6; readerNumber++) {
            workerThreads.add(new Thread(() -> {
                for (int lookupCount = 0; lookupCount < 5; lookupCount++) {
                    String productName = productNames[ThreadLocalRandom.current().nextInt(productNames.length)];
                    Integer currentPrice = priceCache.getPrice(productName);
                    System.out.println(Thread.currentThread().getName() + " read " + productName + " = " + currentPrice);
                    pause(50);
                }
            }, "Reader-" + readerNumber));
        }

        // Writer threads update prices less often
        for (int writerNumber = 1; writerNumber <= 2; writerNumber++) {
            workerThreads.add(new Thread(() -> {
                for (int updateCount = 0; updateCount < 3; updateCount++) {
                    String productName = productNames[ThreadLocalRandom.current().nextInt(productNames.length)];
                    int newPrice = ThreadLocalRandom.current().nextInt(1000, 60001);
                    priceCache.updatePrice(productName, newPrice);
                    System.out.println(Thread.currentThread().getName() + " UPDATED " + productName + " -> " + newPrice);
                    pause(120);
                }
            }, "Writer-" + writerNumber));
        }

        // Start every thread, then wait for all of them to finish
        for (Thread workerThread : workerThreads) {
            workerThread.start();
        }
        for (Thread workerThread : workerThreads) {
            workerThread.join();
        }

        System.out.println("Final prices: " + priceCache.getSnapshot());
    }
}