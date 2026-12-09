package javaGenerics;

import java.util.Arrays;
import java.util.Scanner;

/*
Generic Utility Methods for Arrays
Write generic static methods that work on arrays of any type:
findMax() and findMin() using a bounded type <T extends Comparable<T>>,
countOccurrences(), indexOf(), swap() and reverse().
Let the user choose between words and whole numbers, read the array and a target value,
and display the results of all the methods.
*/
public class GenericMethodsUtility {

    // <T extends Comparable<T>> allows compareTo() on the elements
    public static <T extends Comparable<T>> T findMax(T[] arr) {
        T max = arr[0];
        for (T item : arr) if (item.compareTo(max) > 0) max = item;
        return max;
    }

    public static <T extends Comparable<T>> T findMin(T[] arr) {
        T min = arr[0];
        for (T item : arr) if (item.compareTo(min) < 0) min = item;
        return min;
    }

    // equals() works for any object type
    public static <T> int countOccurrences(T[] arr, T target) {
        int count = 0;
        for (T item : arr) if (item.equals(target)) count++;
        return count;
    }

    public static <T> int indexOf(T[] arr, T target) {
        for (int i = 0; i < arr.length; i++) if (arr[i].equals(target)) return i;
        return -1;
    }

    public static <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // reverse reuses the generic swap method
    public static <T> void reverse(T[] arr) {
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) swap(arr, i, j);
    }

    // one generic method runs every utility on any comparable type
    private static <T extends Comparable<T>> void process(T[] arr, T target) {
        System.out.println("Array       : " + Arrays.toString(arr));
        System.out.println("Max         : " + findMax(arr));
        System.out.println("Min         : " + findMin(arr));
        System.out.println("Occurrences of " + target + " : " + countOccurrences(arr, target));
        System.out.println("First index of " + target + " : " + indexOf(arr, target));
        reverse(arr);
        System.out.println("Reversed    : " + Arrays.toString(arr));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Words  2. Whole numbers");
        System.out.print("Choose: ");
        int type = readIntInRange(sc, 1, 2);

        if (type == 1) {
            System.out.print("Enter words separated by spaces: ");
            String[] words = readLine(sc, "\\S+");
            System.out.print("Enter the word to search: ");
            String target = readLine(sc, "\\S+")[0];
            process(words, target);
        } else {
            System.out.print("Enter numbers separated by spaces: ");
            String[] parts = readLine(sc, "-?\\d{1,9}");
            // Integer[] is needed because generics do not work with primitive int
            Integer[] nums = new Integer[parts.length];
            for (int i = 0; i < parts.length; i++) nums[i] = Integer.parseInt(parts[i]);
            System.out.print("Enter the number to search: ");
            Integer target = Integer.parseInt(readLine(sc, "-?\\d{1,9}")[0]);
            process(nums, target);
        }
        sc.close();
    }

    // keeps asking until every token matches the given pattern
    private static String[] readLine(Scanner sc, String tokenPattern) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches(tokenPattern + "(\\s+" + tokenPattern + ")*")) return line.split("\\s+");
            System.out.print("Invalid input. Enter again: ");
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