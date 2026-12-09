package javaGenerics;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
Unbounded, Upper-Bounded and Lower-Bounded Wildcards
Write three generic methods:
printAll(List<?>) that prints a list of any type,
sumAll(List<? extends Number>) that returns the sum of any numeric list,
and addSquares(List<? super Integer>, int n) that adds the squares from 1 to N into the list.
Read a list of integers, a list of decimals and N from the user and demonstrate all three methods.
*/
public class WildcardMethodsDemo {

    // unbounded wildcard: can read elements only as Object
    public static void printAll(List<?> list) {
        for (Object item : list) System.out.print(item + " ");
        System.out.println();
    }

    // upper-bounded (producer): safe to read as Number, cannot add
    public static double sumAll(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list) sum += n.doubleValue();
        return sum;
    }

    // lower-bounded (consumer): safe to add Integer values
    public static void addSquares(List<? super Integer> list, int n) {
        for (int i = 1; i <= n; i++) list.add(i * i);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter whole numbers separated by spaces: ");
        List<Integer> ints = new ArrayList<>();
        for (String s : readNumberLine(sc, "-?\\d{1,6}")) ints.add(Integer.parseInt(s));

        System.out.print("Enter decimal numbers separated by spaces: ");
        List<Double> doubles = new ArrayList<>();
        for (String s : readNumberLine(sc, "-?\\d{1,6}(\\.\\d+)?")) doubles.add(Double.parseDouble(s));

        System.out.print("Enter N for squares (1-20): ");
        int n = readIntInRange(sc, 1, 20);

        System.out.print("printAll(integers) : ");
        printAll(ints);
        System.out.print("printAll(decimals) : ");
        printAll(doubles);

        // both List<Integer> and List<Double> are accepted by ? extends Number
        System.out.println("sumAll(integers)   : " + sumAll(ints));
        System.out.println("sumAll(decimals)   : " + sumAll(doubles));

        // List<Number> and List<Object> are both super types of Integer
        List<Number> numbers = new ArrayList<>();
        addSquares(numbers, n);
        List<Object> objects = new ArrayList<>(List.of("start"));
        addSquares(objects, n);

        System.out.println("addSquares(List<Number>) : " + numbers);
        System.out.println("addSquares(List<Object>) : " + objects);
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