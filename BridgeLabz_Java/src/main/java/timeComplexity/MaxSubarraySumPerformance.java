package timeComplexity;

import java.util.Random;
import java.util.Scanner;

/*
 * Maximum Subarray Sum Performance
 *
 * Given an array of N integers (positive and negative), find the maximum sum of
 * any contiguous subarray. Compare three approaches for different values of N
 * entered by the user:
 *   1. Cubic Brute Force: try every subarray and add its elements    (O(N^3))
 *   2. Quadratic: try every subarray using a running sum              (O(N^2))
 *   3. Kadane's Algorithm: single pass                                (O(N))
 * Display the maximum sum, the start and end indices of the subarray, and the
 * time taken by each approach.
 * If an approach would take too long for a value of N, display "Unfeasible".
 */
public class MaxSubarraySumPerformance {

    static final int CUBIC_LIMIT = 1_500;
    static final int QUADRATIC_LIMIT = 30_000;
    static final int MAX_SIZE = 50_000_000;

    // 1. O(N^3): for every (i, j), add up the elements from i to j again
    static long cubic(int[] a) {
        long best = Long.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            for (int j = i; j < a.length; j++) {
                long sum = 0;
                for (int k = i; k <= j; k++) sum += a[k];   // recomputes the whole sum each time
                best = Math.max(best, sum);
            }
        }
        return best;
    }

    // 2. O(N^2): extend the subarray one element at a time and keep a running sum
    static long quadratic(int[] a) {
        long best = Long.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            long sum = 0;
            for (int j = i; j < a.length; j++) {
                sum += a[j];                                // reuse the previous sum
                best = Math.max(best, sum);
            }
        }
        return best;
    }

    // 3. O(N) Kadane: keep the best sum of a subarray ending at index i
    // returns {maxSum, startIndex, endIndex}
    static long[] kadane(int[] a) {
        long best = a[0], current = a[0];
        int start = 0, bestStart = 0, bestEnd = 0;

        for (int i = 1; i < a.length; i++) {
            // either extend the current subarray or start a new one at i
            if (a[i] > current + a[i]) {
                current = a[i];
                start = i;
            } else {
                current += a[i];
            }
            if (current > best) {        // found a better subarray
                best = current;
                bestStart = start;
                bestEnd = i;
            }
        }
        return new long[]{best, bestStart, bestEnd};
    }

    static String ms(long nanos) {
        return String.format("%.3f ms", nanos / 1_000_000.0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of dataset sizes to test: ");
        int count = sc.nextInt();
        if (count <= 0) {
            System.out.println("Count must be positive.");
            sc.close();
            return;
        }

        int[] sizes = new int[count];
        for (int i = 0; i < count; i++) {
            System.out.print("Enter dataset size " + (i + 1) + ": ");
            sizes[i] = sc.nextInt();
            if (sizes[i] <= 0 || sizes[i] > MAX_SIZE) {
                System.out.println("Size must be between 1 and " + MAX_SIZE + ".");
                sc.close();
                return;
            }
        }

        Random rand = new Random(42);

        System.out.printf("%n%-10s | %-12s | %-20s | %-20s | %-14s%n",
                "Size (N)", "Max Sum", "Cubic (O(N^3))", "Quadratic (O(N^2))", "Kadane (O(N))");
        System.out.println("-----------------------------------------------------------------------------------------");

        for (int n : sizes) {
            // random values between -100 and 100
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rand.nextInt(201) - 100;

            // Kadane is always fast, so its result is the reference answer
            long s = System.nanoTime();
            long[] k = kadane(a);
            String kadaneTime = ms(System.nanoTime() - s);

            String quadTime;
            if (n > QUADRATIC_LIMIT) {
                quadTime = "Unfeasible";
            } else {
                s = System.nanoTime();
                long q = quadratic(a);
                quadTime = ms(System.nanoTime() - s) + (q == k[0] ? "" : " MISMATCH");
            }

            String cubicTime;
            if (n > CUBIC_LIMIT) {
                cubicTime = "Unfeasible";
            } else {
                s = System.nanoTime();
                long c = cubic(a);
                cubicTime = ms(System.nanoTime() - s) + (c == k[0] ? "" : " MISMATCH");
            }

            System.out.printf("%-10d | %-12d | %-20s | %-20s | %-14s%n",
                    n, k[0], cubicTime, quadTime, kadaneTime);
            System.out.println("           subarray from index " + k[1] + " to " + k[2]);
        }

        System.out.println("\nResult: Kadane's Algorithm solves the problem in one pass (O(N)).");
        System.out.println("The O(N^2) and O(N^3) approaches become unusable as N grows.");

        sc.close();
    }
}