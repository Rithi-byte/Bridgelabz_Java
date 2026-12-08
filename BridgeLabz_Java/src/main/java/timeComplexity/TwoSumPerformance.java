package timeComplexity;

import java.util.*;

/*
 * Two Sum Problem Performance
 *
 * Given an array of N integers and a target sum, find a pair of elements whose
 * sum is equal to the target. Compare three approaches for different values of N
 * entered by the user:
 *   1. Brute Force: check every pair                         (O(N^2))
 *   2. Sorting + Two Pointers                                (O(N log N))
 *   3. HashMap / HashSet lookup                              (O(N))
 * The target is chosen as the sum of the last two elements, so a pair always exists.
 * Display the pair found and the time taken by each approach.
 * If the brute force approach would take too long, display "Unfeasible".
 */
public class TwoSumPerformance {

    static final int BRUTE_LIMIT = 20_000;
    static final int MAX_SIZE = 10_000_000;

    // 1. Brute force: try every pair (i, j)
    static long[] bruteForce(int[] a, long target) {
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if ((long) a[i] + a[j] == target) return new long[]{a[i], a[j]};
            }
        }
        return null;
    }

    // 2. Sort a copy, then move two pointers toward each other
    static long[] twoPointers(int[] a, long target) {
        int[] s = a.clone();
        Arrays.sort(s);
        int lo = 0, hi = s.length - 1;
        while (lo < hi) {
            long sum = (long) s[lo] + s[hi];
            if (sum == target) return new long[]{s[lo], s[hi]};
            if (sum < target) lo++;    // need a bigger sum
            else hi--;                 // need a smaller sum
        }
        return null;
    }

    // 3. HashSet: for each x, check whether (target - x) was already seen
    static long[] hashing(int[] a, long target) {
        Set<Long> seen = new HashSet<>();
        for (int x : a) {
            long need = target - x;
            if (seen.contains(need)) return new long[]{need, x};
            seen.add((long) x);
        }
        return null;
    }

    static String ms(long nanos) {
        return String.format("%.3f ms", nanos / 1_000_000.0);
    }

    static String pair(long[] p) {
        return p == null ? "none" : "(" + p[0] + ", " + p[1] + ")";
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
            if (sizes[i] < 2 || sizes[i] > MAX_SIZE) {
                System.out.println("Size must be between 2 and " + MAX_SIZE + ".");
                sc.close();
                return;
            }
        }

        Random rand = new Random(42);

        System.out.printf("%n%-10s | %-22s | %-16s | %-14s%n",
                "Size (N)", "Brute Force", "Sort + 2 Ptr", "HashSet");
        System.out.println("-----------------------------------------------------------------------");

        for (int n : sizes) {
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rand.nextInt(1_000_000_000);
            long target = (long) a[n - 2] + a[n - 1];   // pair near the end = worst case

            String bruteTime;
            if (n > BRUTE_LIMIT) {
                bruteTime = "Unfeasible (O(N^2))";
            } else {
                long s = System.nanoTime();
                bruteForce(a, target);
                bruteTime = ms(System.nanoTime() - s);
            }

            long s = System.nanoTime();
            twoPointers(a, target);
            String ptrTime = ms(System.nanoTime() - s);

            s = System.nanoTime();
            long[] p = hashing(a, target);
            String hashTime = ms(System.nanoTime() - s);

            System.out.printf("%-10d | %-22s | %-16s | %-14s%n", n, bruteTime, ptrTime, hashTime);
            System.out.println("           target = " + target + ", pair found = " + pair(p));
        }

        System.out.println("\nResult: Brute force is O(N^2) and becomes unusable for large N.");
        System.out.println("Sorting + two pointers is O(N log N); HashSet lookup is the fastest at O(N).");

        sc.close();
    }
}