package lambdaExpression;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

/*
Filter Numbers Using Predicate
Read a list of integers and a threshold value K from the user.
Create Predicate lambdas for even numbers, prime numbers and numbers greater than K.
Using and(), or() and negate(), display:
even numbers, odd numbers, prime numbers, even numbers greater than K, and numbers that are prime or greater than K.
*/
public class PredicateNumberFilter {

    // returns only the elements for which the predicate is true
    private static List<Integer> filter(List<Integer> list, Predicate<Integer> condition) {
        List<Integer> result = new ArrayList<>();
        for (int n : list) {
            if (condition.test(n)) result.add(n);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numbers separated by spaces: ");
        List<Integer> numbers = readIntList(sc);
        System.out.print("Enter K: ");
        int k = readInt(sc);

        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> greaterThanK = n -> n > k;

        // multi-line lambda with a block body
        Predicate<Integer> isPrime = n -> {
            if (n < 2) return false;
            for (int i = 2; (long) i * i <= n; i++) {
                if (n % i == 0) return false;
            }
            return true;
        };

        System.out.println("Even                : " + filter(numbers, isEven));
        // negate() reverses the condition
        System.out.println("Odd                 : " + filter(numbers, isEven.negate()));
        System.out.println("Prime               : " + filter(numbers, isPrime));
        // and() needs both conditions to be true
        System.out.println("Even and > " + k + "        : " + filter(numbers, isEven.and(greaterThanK)));
        // or() needs at least one condition to be true
        System.out.println("Prime or > " + k + "        : " + filter(numbers, isPrime.or(greaterThanK)));
        sc.close();
    }

    // keeps asking until a line of whole numbers is entered
    private static List<Integer> readIntList(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("-?\\d{1,9}(\\s+-?\\d{1,9})*")) {
                List<Integer> list = new ArrayList<>();
                for (String s : line.split("\\s+")) list.add(Integer.parseInt(s));
                return list;
            }
            System.out.print("Enter whole numbers separated by spaces: ");
        }
    }

    // keeps asking until a whole number is entered
    private static int readInt(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("-?\\d{1,9}")) return Integer.parseInt(line);
            System.out.print("Enter a whole number: ");
        }
    }
}