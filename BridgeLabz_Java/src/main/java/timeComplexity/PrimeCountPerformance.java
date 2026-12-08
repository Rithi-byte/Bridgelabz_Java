package timeComplexity;

import java.util.Scanner;

/*
 * Counting Prime Numbers up to N
 *
 * Compare three approaches for counting the prime numbers from 1 to N,
 * for different values of N entered by the user:
 *   1. Naive check: test every number from 2 to i-1 as a divisor      (O(N^2))
 *   2. Square root check: test divisors only up to sqrt(i)            (O(N * sqrt(N)))
 *   3. Sieve of Eratosthenes: cross out multiples of each prime       (O(N log log N))
 * Display the number of primes found and the time taken by each approach.
 * If an approach would take too long for a value of N, display "Unfeasible".
 */
public class PrimeCountPerformance {

    static final int NAIVE_LIMIT = 50_000;
    static final int SQRT_LIMIT = 5_000_000;
    static final int MAX_N = 50_000_000;

    // 1. Naive: try every divisor below i
    static int countNaive(int n) {
        int count = 0;
        for (int i = 2; i <= n; i++) {
            boolean prime = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) { prime = false; break; }
            }
            if (prime) count++;
        }
        return count;
    }

    // 2. Square root: if i has a divisor, one of them is <= sqrt(i)
    static int countSqrt(int n) {
        int count = 0;
        for (int i = 2; i <= n; i++) {
            boolean prime = true;
            for (int j = 2; (long) j * j <= i; j++) {   // j * j <= i avoids calling Math.sqrt
                if (i % j == 0) { prime = false; break; }
            }
            if (prime) count++;
        }
        return count;
    }

    // 3. Sieve: mark multiples of each prime as not prime
    static int countSieve(int n) {
        if (n < 2) return 0;
        boolean[] composite = new boolean[n + 1];        // false = still possibly prime
        for (int i = 2; (long) i * i <= n; i++) {
            if (!composite[i]) {
                for (int j = i * i; j <= n; j += i) composite[j] = true; // start at i*i
            }
        }
        int count = 0;
        for (int i = 2; i <= n; i++) if (!composite[i]) count++;
        return count;
    }

    static String ms(long nanos) {
        return String.format("%.3f ms", nanos / 1_000_000.0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many values of N to test: ");
        int count = sc.nextInt();
        if (count <= 0) {
            System.out.println("Count must be positive.");
            sc.close();
            return;
        }

        int[] values = new int[count];
        for (int i = 0; i < count; i++) {
            System.out.print("Enter N " + (i + 1) + ": ");
            values[i] = sc.nextInt();
            if (values[i] < 1 || values[i] > MAX_N) {
                System.out.println("N must be between 1 and " + MAX_N + ".");
                sc.close();
                return;
            }
        }

        System.out.printf("%n%-10s | %-8s | %-22s | %-22s | %-14s%n",
                "N", "Primes", "Naive (O(N^2))", "Sqrt (O(N*sqrtN))", "Sieve");
        System.out.println("--------------------------------------------------------------------------------------");

        for (int n : values) {
            // the sieve is always fast, so its count is the reference answer
            long s = System.nanoTime();
            int primes = countSieve(n);
            String sieveTime = ms(System.nanoTime() - s);

            String sqrtTime;
            if (n > SQRT_LIMIT) {
                sqrtTime = "Unfeasible";
            } else {
                s = System.nanoTime();
                int c = countSqrt(n);
                sqrtTime = ms(System.nanoTime() - s) + (c == primes ? "" : " MISMATCH");
            }

            String naiveTime;
            if (n > NAIVE_LIMIT) {
                naiveTime = "Unfeasible";
            } else {
                s = System.nanoTime();
                int c = countNaive(n);
                naiveTime = ms(System.nanoTime() - s) + (c == primes ? "" : " MISMATCH");
            }

            System.out.printf("%-10d | %-8d | %-22s | %-22s | %-14s%n",
                    n, primes, naiveTime, sqrtTime, sieveTime);
        }

        System.out.println("\nResult: The Sieve of Eratosthenes is the fastest way to count many primes.");
        System.out.println("Checking only up to sqrt(i) is much better than the naive method.");

        sc.close();
    }
}