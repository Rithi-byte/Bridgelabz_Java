package javaMixedProblems.stringBuilderBuffer;

import java.util.Scanner;

/*
 * Thread Safety of StringBuffer vs StringBuilder
 *
 * Write a program where two threads append characters to the same shared object
 * at the same time.
 *   1. Run the test using a shared StringBuilder.
 *   2. Run the test using a shared StringBuffer.
 * Each thread appends a character N times, where N is entered by the user.
 * Compare the expected length (2 * N) with the actual length for both and
 * state which class is thread-safe.
 */
public class StringBufferThreadSafety {

    // Two threads append to the same StringBuilder (not synchronized)
    public static int testBuilder(int n) throws InterruptedException {
        StringBuilder sb = new StringBuilder();

        Runnable task = () -> {
            try {
                for (int i = 0; i < n; i++) sb.append('a');
            } catch (Exception e) {
                // unsynchronized updates can even throw ArrayIndexOutOfBoundsException
                System.out.println("  StringBuilder thread crashed: " + e.getClass().getSimpleName());
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start(); t2.start();
        t1.join();  t2.join();   // wait until both threads finish
        return sb.length();
    }

    // Two threads append to the same StringBuffer (synchronized methods)
    public static int testBuffer(int n) throws InterruptedException {
        StringBuffer sbf = new StringBuffer();

        Runnable task = () -> {
            for (int i = 0; i < n; i++) sbf.append('a'); // only one thread can append at a time
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start(); t2.start();
        t1.join();  t2.join();
        return sbf.length();
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of appends per thread (try 100000): ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number must be positive.");
            sc.close();
            return;
        }

        int expected = 2 * n;
        int builderLen = testBuilder(n);
        int bufferLen = testBuffer(n);

        System.out.println("\nExpected length      : " + expected);
        System.out.println("StringBuilder length : " + builderLen
                + (builderLen == expected ? "  (correct this time)" : "  (WRONG - data lost)"));
        System.out.println("StringBuffer length  : " + bufferLen
                + (bufferLen == expected ? "  (correct)" : "  (WRONG)"));

        System.out.println("\nConclusion: StringBuffer is thread-safe (synchronized).");
        System.out.println("StringBuilder is faster but NOT thread-safe.");

        sc.close();
    }
}