package javaGenerics;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
Statistics Using a Bounded Type Parameter
Create a generic class NumberStats<T extends Number> that stores a list of numbers.
Add methods to calculate the sum, average, maximum and minimum using doubleValue().
Let the user choose between whole numbers and decimal numbers, read the values,
and display the statistics using NumberStats<Integer> or NumberStats<Double>.
*/
// T extends Number means only Integer, Double, Long, etc. are allowed
class NumberStats<T extends Number> {
    private final List<T> values;

    NumberStats(List<T> values) {
        this.values = values;
    }

    // doubleValue() is available because T is bounded by Number
    public double sum() {
        double total = 0;
        for (T v : values) total += v.doubleValue();
        return total;
    }

    public double average() {
        return sum() / values.size();
    }

    public T max() {
        T best = values.get(0);
        for (T v : values) if (v.doubleValue() > best.doubleValue()) best = v;
        return best;
    }

    public T min() {
        T best = values.get(0);
        for (T v : values) if (v.doubleValue() < best.doubleValue()) best = v;
        return best;
    }

    public void printReport() {
        System.out.println("Values  : " + values);
        System.out.println("Sum     : " + sum());
        System.out.printf("Average : %.2f%n", average());
        System.out.println("Max     : " + max());
        System.out.println("Min     : " + min());
    }
}

public class BoundedTypeStatistics {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Whole numbers  2. Decimal numbers");
        System.out.print("Choose: ");
        int type = readIntInRange(sc, 1, 2);

        System.out.print("Enter numbers separated by spaces: ");

        if (type == 1) {
            List<Integer> ints = new ArrayList<>();
            for (String s : readNumberLine(sc, "-?\\d{1,9}")) ints.add(Integer.parseInt(s));
            new NumberStats<>(ints).printReport();
        } else {
            List<Double> doubles = new ArrayList<>();
            for (String s : readNumberLine(sc, "-?\\d{1,9}(\\.\\d+)?")) doubles.add(Double.parseDouble(s));
            new NumberStats<>(doubles).printReport();
        }
        // NumberStats<String> would not compile, because String is not a Number
        sc.close();
    }

    // keeps asking until every token matches the number pattern
    private static String[] readNumberLine(Scanner sc, String tokenPattern) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches(tokenPattern + "(\\s+" + tokenPattern + ")*")) return line.split("\\s+");
            System.out.print("Invalid input. Enter numbers separated by spaces: ");
        }
    }

    // keeps asking until a number within the range is entered
    private static int readIntInRange(Scanner sc, int min, int max) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("-?\\d{1,9}")) {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
            }
            System.out.print("Enter a number between " + min + " and " + max + ": ");
        }
    }
}