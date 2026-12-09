package streamAPI;

import java.util.Scanner;
import java.util.stream.IntStream;

/*
Sequential vs Parallel Stream Performance
Read a number N from the user.
Count the prime numbers from 2 to N using a sequential stream and then a parallel stream.
Display both counts, the time taken by each in milliseconds, and which one was faster.
*/
public class ParallelStreamPerformance {

    // checks primality by trying divisors up to the square root
    private static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N (1000 to 10000000): ");
        int n = readIntInRange(sc, 1000, 10_000_000);

        // sequential stream runs on a single thread
        long start = System.nanoTime();
        long seqCount = IntStream.rangeClosed(2, n).filter(ParallelStreamPerformance::isPrime).count();
        double seqMs = (System.nanoTime() - start) / 1_000_000.0;

        // parallel() splits the range across multiple CPU cores (ForkJoinPool)
        start = System.nanoTime();
        long parCount = IntStream.rangeClosed(2, n).parallel().filter(ParallelStreamPerformance::isPrime).count();
        double parMs = (System.nanoTime() - start) / 1_000_000.0;

        System.out.println("Available processors: " + Runtime.getRuntime().availableProcessors());
        System.out.printf("Sequential : %d primes in %.2f ms%n", seqCount, seqMs);
        System.out.printf("Parallel   : %d primes in %.2f ms%n", parCount, parMs);
        System.out.println(parMs < seqMs ? "Parallel stream was faster." : "Sequential stream was faster.");
        sc.close();
    }

    // keeps asking until a number within the range is entered
    private static int readIntInRange(Scanner sc, int min, int max) {
        while (true) {
            String line = sc.nextLine().trim().replace("_", "");
            if (line.matches("\\d{1,9}")) {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
            }
            System.out.print("Enter a number between " + min + " and " + max + ": ");
        }
    }
}