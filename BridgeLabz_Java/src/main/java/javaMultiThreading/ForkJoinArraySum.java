package javaMultiThreading;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ThreadLocalRandom;

/*
 * Problem 7: Divide-and-Conquer Sum using Fork/Join
 *
 * Find the sum of an array of 10 million random numbers (each 1 to 100).
 *  - Write a RecursiveTask that keeps splitting the array in half until a
 *    piece has 10,000 elements or fewer, then sums that piece with a loop.
 *  - Run the task on a ForkJoinPool.
 *  - Check the result against a simple single-threaded loop and print the
 *    time each approach takes.
 */
public class ForkJoinArraySum {

    // Task that sums numbers[startIndex] up to (but not including) numbers[endIndex]
    static class ArraySumTask extends RecursiveTask<Long> {
        private static final int SPLIT_THRESHOLD = 10_000;
        private final int[] numbers;
        private final int startIndex;
        private final int endIndex;

        ArraySumTask(int[] numbers, int startIndex, int endIndex) {
            this.numbers = numbers;
            this.startIndex = startIndex;
            this.endIndex = endIndex;
        }

        @Override
        protected Long compute() {
            // Small piece: sum it directly
            if (endIndex - startIndex <= SPLIT_THRESHOLD) {
                long pieceSum = 0;
                for (int index = startIndex; index < endIndex; index++) {
                    pieceSum += numbers[index];
                }
                return pieceSum;
            }

            // Large piece: split into two halves
            int middleIndex = (startIndex + endIndex) / 2;
            ArraySumTask leftHalfTask = new ArraySumTask(numbers, startIndex, middleIndex);
            ArraySumTask rightHalfTask = new ArraySumTask(numbers, middleIndex, endIndex);

            // Run the left half in another thread, compute the right half in this one
            leftHalfTask.fork();
            long rightHalfSum = rightHalfTask.compute();
            long leftHalfSum = leftHalfTask.join();
            return leftHalfSum + rightHalfSum;
        }
    }

    public static void main(String[] args) {
        int arraySize = 10_000_000;
        int[] randomNumbers = new int[arraySize];

        // Fill the array with random numbers from 1 to 100
        for (int index = 0; index < arraySize; index++) {
            randomNumbers[index] = ThreadLocalRandom.current().nextInt(1, 101);
        }

        // Single-threaded sum for comparison
        long sequentialStartTime = System.currentTimeMillis();
        long sequentialSum = 0;
        for (int number : randomNumbers) {
            sequentialSum += number;
        }
        long sequentialDuration = System.currentTimeMillis() - sequentialStartTime;

        // Fork/Join sum
        ForkJoinPool forkJoinPool = new ForkJoinPool();
        long parallelStartTime = System.currentTimeMillis();
        long parallelSum = forkJoinPool.invoke(new ArraySumTask(randomNumbers, 0, arraySize));
        long parallelDuration = System.currentTimeMillis() - parallelStartTime;
        forkJoinPool.shutdown();

        System.out.println("Sequential sum: " + sequentialSum + " in " + sequentialDuration + " ms");
        System.out.println("Fork/Join sum:  " + parallelSum + " in " + parallelDuration + " ms");
        System.out.println("Results match: " + (sequentialSum == parallelSum));
    }
}
