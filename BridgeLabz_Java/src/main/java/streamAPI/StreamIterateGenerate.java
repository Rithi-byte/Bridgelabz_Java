package streamAPI;

import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/*
Creating Streams with iterate, generate and range
Read N and a limit L from the user and use stream creation methods to display:
the first N Fibonacci numbers using Stream.iterate(), the powers of 2 up to L using iterate() with a condition,
the sum of even numbers from 1 to N using IntStream.rangeClosed(),
the Fibonacci numbers below 10 using takeWhile() and the rest using dropWhile(),
and N random dice rolls using Stream.generate().
*/
public class StreamIterateGenerate {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter N (1-50): ");
        int n = readIntInRange(sc, 1, 50);
        System.out.print("Enter limit L for powers of 2: ");
        int limit = readIntInRange(sc, 1, 1_000_000_000);

        // each element is a pair {current, next}; map keeps only the current value
        List<Long> fibonacci = Stream.iterate(new long[]{0, 1}, f -> new long[]{f[1], f[0] + f[1]})
                .limit(n)
                .map(f -> f[0])
                .collect(Collectors.toList());

        // iterate(seed, hasNext, next) stops when the condition becomes false (Java 9+)
        List<Long> powersOf2 = Stream.iterate(1L, x -> x <= limit, x -> x * 2)
                .collect(Collectors.toList());

        int evenSum = IntStream.rangeClosed(1, n).filter(x -> x % 2 == 0).sum();

        // takeWhile keeps elements until the condition first fails, dropWhile skips them
        List<Long> below10 = fibonacci.stream().takeWhile(x -> x < 10).collect(Collectors.toList());
        List<Long> from10 = fibonacci.stream().dropWhile(x -> x < 10).collect(Collectors.toList());

        // generate() creates an infinite stream, so limit() is required
        List<Integer> dice = Stream.generate(() -> random.nextInt(6) + 1)
                .limit(n)
                .collect(Collectors.toList());

        System.out.println("Fibonacci (first " + n + ") : " + fibonacci);
        System.out.println("Powers of 2 up to " + limit + " : " + powersOf2);
        System.out.println("Sum of evens 1.." + n + "    : " + evenSum);
        System.out.println("takeWhile (< 10)      : " + below10);
        System.out.println("dropWhile (< 10)      : " + from10);
        System.out.println("Dice rolls            : " + dice);
        sc.close();
    }

    // keeps asking until a number within the range is entered
    private static int readIntInRange(Scanner sc, int min, int max) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("\\d{1,10}")) {
                long value = Long.parseLong(line);
                if (value >= min && value <= max) return (int) value;
            }
            System.out.print("Enter a number between " + min + " and " + max + ": ");
        }
    }
}