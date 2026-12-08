package timeComplexity;

import java.util.Scanner;

/*
 * String Concatenation Performance
 *
 * Compare the performance of String (O(N^2)), StringBuilder (O(N)) and
 * StringBuffer (O(N)) when concatenating strings N times, for different values
 * of N entered by the user.
 *   1. Using String (immutable, creates a new object every time)
 *   2. Using StringBuilder (fast, mutable, not thread-safe)
 *   3. Using StringBuffer (thread-safe, slightly slower than StringBuilder)
 * Display the time taken by each approach in a table.
 * If String concatenation would take too long, display "Unfeasible".
 */
public class StringConcatenationPerformance {

    static final int STRING_LIMIT = 50_000;     // above this, String += becomes very slow
    static final int MAX_OPS = 10_000_000;

    // String: every += copies the whole old string into a new object
    static int concatString(int n) {
        String s = "";
        for (int i = 0; i < n; i++) s += "a";
        return s.length();
    }

    // StringBuilder: appends into one growing buffer
    static int concatBuilder(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append("a");
        return sb.length();
    }

    // StringBuffer: same as StringBuilder but every method is synchronized
    static int concatBuffer(int n) {
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < n; i++) sbf.append("a");
        return sbf.length();
    }

    static String ms(long nanos) {
        return String.format("%.3f ms", nanos / 1_000_000.0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of operation counts to test: ");
        int count = sc.nextInt();
        if (count <= 0) {
            System.out.println("Count must be positive.");
            sc.close();
            return;
        }

        int[] ops = new int[count];
        for (int i = 0; i < count; i++) {
            System.out.print("Enter operations count " + (i + 1) + ": ");
            ops[i] = sc.nextInt();
            if (ops[i] <= 0 || ops[i] > MAX_OPS) {
                System.out.println("Count must be between 1 and " + MAX_OPS + ".");
                sc.close();
                return;
            }
        }

        System.out.printf("%n%-12s | %-22s | %-14s | %-14s%n",
                "Operations", "String", "StringBuilder", "StringBuffer");
        System.out.println("----------------------------------------------------------------------");

        for (int n : ops) {
            // String (skipped if too large)
            String strTime;
            if (n > STRING_LIMIT) {
                strTime = "Unfeasible (O(N^2))";
            } else {
                long s = System.nanoTime();
                concatString(n);
                strTime = ms(System.nanoTime() - s);
            }

            long s = System.nanoTime();
            concatBuilder(n);
            String builderTime = ms(System.nanoTime() - s);

            s = System.nanoTime();
            concatBuffer(n);
            String bufferTime = ms(System.nanoTime() - s);

            System.out.printf("%-12d | %-22s | %-14s | %-14s%n", n, strTime, builderTime, bufferTime);
        }

        System.out.println("\nResult: StringBuilder and StringBuffer are far more efficient than String.");
        System.out.println("Use StringBuilder for single-threaded code and StringBuffer for multi-threaded code.");

        sc.close();
    }
}