package timeComplexity;

import java.util.Scanner;

/*
 * Recursive vs Iterative Fibonacci Computation
 *
 * Compare the Recursive (O(2^N)) and Iterative (O(N)) solutions for finding
 * the Nth Fibonacci number, for different values of N entered by the user.
 * Display the Fibonacci value and the time taken by each approach in a table.
 * If the recursive approach would take too long, display "Unfeasible".
 * N must be between 0 and 92 (the largest Fibonacci number that fits in a long).
 */
public class FibonacciPerformance {

    static final int RECURSIVE_LIMIT = 40;   // above this, recursion takes too long
    static final int MAX_N = 92;             // fib(93) overflows a long

    // Recursive: each call makes two more calls, so the work grows exponentially
    public static long fibonacciRecursive(int n) {
        if (n <= 1) return n;
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    // Iterative: one loop, keeping only the last two values
    public static long fibonacciIterative(int n) {
        if (n <= 1) return n;        // the original code returned 1 for n = 0
        long a = 0, b = 1, sum;
        for (int i = 2; i <= n; i++) {
            sum = a + b;
            a = b;
            b = sum;
        }
        return b;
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
            if (values[i] < 0 || values[i] > MAX_N) {
                System.out.println("N must be between 0 and " + MAX_N + ".");
                sc.close();
                return;
            }
        }

        System.out.printf("%n%-5s | %-22s | %-24s | %-12s%n",
                "N", "Fibonacci Value", "Recursive", "Iterative");
        System.out.println("------------------------------------------------------------------------");

        for (int n : values) {
            // Iterative is always fast
            long start = System.nanoTime();
            long value = fibonacciIterative(n);
            String iterTime = ms(System.nanoTime() - start);

            // Recursive (skipped if too large)
            String recTime;
            if (n > RECURSIVE_LIMIT) {
                recTime = "Unfeasible (O(2^N))";
            } else {
                start = System.nanoTime();
                long r = fibonacciRecursive(n);
                recTime = ms(System.nanoTime() - start) + (r == value ? "" : " MISMATCH");
            }

            System.out.printf("%-5d | %-22d | %-24s | %-12s%n", n, value, recTime, iterTime);
        }

        System.out.println("\nResult: Recursion becomes unusable for large N because the work grows exponentially.");
        System.out.println("The iterative approach is much faster and uses O(1) memory.");

        sc.close();
    }
}