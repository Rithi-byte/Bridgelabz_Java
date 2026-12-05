package javaMultiThreading;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/*
 * Problem 2: Parallel Prime Counter using Callable and Future
 *
 * Count how many prime numbers exist between 1 and 2,000,000.
 *  - First count them with a single thread and measure the time.
 *  - Then split the range into equal chunks, one per CPU core.
 *  - Count each chunk in a Callable task submitted to an ExecutorService.
 *  - Collect the partial counts with Future.get() and add them up.
 *  - Print both counts (they must match) and both running times.
 */
public class ParallelPrimeCounter {

    private static final int UPPER_LIMIT = 2_000_000;

    // Checks whether a single number is prime
    private static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        // Even numbers other than 2 are not prime
        if (number % 2 == 0) {
            return number == 2;
        }
        // Only odd divisors up to the square root need to be checked
        for (int divisor = 3; (long) divisor * divisor <= number; divisor += 2) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    // Counts the primes from rangeStart to rangeEnd, both inclusive
    private static int countPrimesInRange(int rangeStart, int rangeEnd) {
        int primeCount = 0;
        for (int number = rangeStart; number <= rangeEnd; number++) {
            if (isPrime(number)) {
                primeCount++;
            }
        }
        return primeCount;
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        // Single-threaded count, used as the baseline
        long sequentialStartTime = System.currentTimeMillis();
        int sequentialPrimeCount = countPrimesInRange(1, UPPER_LIMIT);
        long sequentialDuration = System.currentTimeMillis() - sequentialStartTime;

        int coreCount = Runtime.getRuntime().availableProcessors();
        int chunkSize = UPPER_LIMIT / coreCount;
        ExecutorService primeWorkerPool = Executors.newFixedThreadPool(coreCount);
        List<Future<Integer>> partialResults = new ArrayList<>();

        long parallelStartTime = System.currentTimeMillis();

        // Create one task per chunk; the last chunk also takes any leftover numbers
        for (int chunkIndex = 0; chunkIndex < coreCount; chunkIndex++) {
            int chunkStart = chunkIndex * chunkSize + 1;
            int chunkEnd = (chunkIndex == coreCount - 1) ? UPPER_LIMIT : chunkStart + chunkSize - 1;
            partialResults.add(primeWorkerPool.submit(() -> countPrimesInRange(chunkStart, chunkEnd)));
        }

        // get() waits for each chunk to finish, then we add its result
        int parallelPrimeCount = 0;
        for (Future<Integer> partialResult : partialResults) {
            parallelPrimeCount += partialResult.get();
        }
        long parallelDuration = System.currentTimeMillis() - parallelStartTime;

        primeWorkerPool.shutdown();

        // Compare the two approaches
        System.out.println("CPU cores used: " + coreCount);
        System.out.println("Sequential count: " + sequentialPrimeCount + " in " + sequentialDuration + " ms");
        System.out.println("Parallel count:   " + parallelPrimeCount + " in " + parallelDuration + " ms");
    }
}