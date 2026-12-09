package streamAPI;

import java.util.ArrayList;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/*
Basic Stream Operations on Numbers
Read a list of integers from the user and use the Stream API to display:
the squares of even numbers, distinct numbers in descending order, the sum using reduce(),
the count, minimum, maximum and average using summary statistics, and the numbers above the average.
*/
public class StreamNumberOperations {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numbers separated by spaces: ");
        List<Integer> numbers = readIntList(sc);

        // filter keeps evens, map squares them, collect gathers into a list
        List<Integer> evenSquares = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toList());

        // distinct removes duplicates, sorted with reversed comparator gives descending order
        List<Integer> distinctDesc = numbers.stream()
                .distinct()
                .sorted((a, b) -> b - a)
                .collect(Collectors.toList());

        // reduce combines all elements starting from identity 0
        int sum = numbers.stream().reduce(0, Integer::sum);

        // mapToInt gives an IntStream which can produce statistics in one pass
        IntSummaryStatistics stats = numbers.stream().mapToInt(Integer::intValue).summaryStatistics();
        double avg = stats.getAverage();

        List<Integer> aboveAvg = numbers.stream()
                .filter(n -> n > avg)
                .collect(Collectors.toList());

        System.out.println("Even squares       : " + evenSquares);
        System.out.println("Distinct (desc)    : " + distinctDesc);
        System.out.println("Sum (reduce)       : " + sum);
        System.out.println("Count/Min/Max      : " + stats.getCount() + " / " + stats.getMin() + " / " + stats.getMax());
        System.out.printf("Average            : %.2f%n", avg);
        System.out.println("Above average      : " + aboveAvg);
        sc.close();
    }

    // keeps asking until a line of whole numbers is entered
    private static List<Integer> readIntList(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("-?\\d{1,4}(\\s+-?\\d{1,4})*")) {
                List<Integer> list = new ArrayList<>();
                for (String s : line.split("\\s+")) list.add(Integer.parseInt(s));
                return list;
            }
            System.out.print("Enter whole numbers (up to 4 digits) separated by spaces: ");
        }
    }
}