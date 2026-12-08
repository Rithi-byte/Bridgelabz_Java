package timeComplexity;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/*
 * Search a Target in a Large Dataset
 *
 * Compare the performance of Linear Search (O(N)) and Binary Search (O(log N))
 * on different dataset sizes entered by the user.
 *   1. Linear Search: scan each element until the target is found.
 *   2. Binary Search: sort the data first (O(N log N)), then perform an O(log N) search.
 * Display the time taken by Linear Search, the sorting step and Binary Search
 * for each dataset size in a table.
 */
public class SearchPerformanceComparison {

    static final int MAX_SIZE = 10_000_000;   // upper limit so the program doesn't run out of memory

    // Linear search: check every element one by one
    static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    // Binary search: only works on sorted data
    static int binarySearch(int[] arr, int target) {
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    // Convert nanoseconds to a millisecond string
    static String ms(long nanos) {
        return String.format("%.3f ms", nanos / 1_000_000.0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of dataset sizes to test: ");
        int count = sc.nextInt();
        if (count <= 0) {
            System.out.println("Count must be positive.");
            sc.close();
            return;
        }

        int[] sizes = new int[count];
        for (int i = 0; i < count; i++) {
            System.out.print("Enter dataset size " + (i + 1) + ": ");
            sizes[i] = sc.nextInt();
            if (sizes[i] <= 0 || sizes[i] > MAX_SIZE) {
                System.out.println("Size must be between 1 and " + MAX_SIZE + ".");
                sc.close();
                return;
            }
        }

        Random rand = new Random(42);  // fixed seed so every run uses the same data

        System.out.printf("%n%-12s | %-14s | %-14s | %-14s%n",
                "Size (N)", "Linear Search", "Sorting", "Binary Search");
        System.out.println("-------------------------------------------------------------");

        for (int n : sizes) {
            // build a random dataset
            int[] data = new int[n];
            for (int i = 0; i < n; i++) data[i] = rand.nextInt();
            int target = data[n - 1];   // the last element is the worst case for linear search

            // Linear search on the unsorted data
            long start = System.nanoTime();
            linearSearch(data, target);
            long linearTime = System.nanoTime() - start;

            // Sorting step needed before binary search
            int[] sorted = data.clone();
            start = System.nanoTime();
            Arrays.sort(sorted);
            long sortTime = System.nanoTime() - start;

            // Binary search on the sorted data
            start = System.nanoTime();
            binarySearch(sorted, target);
            long binaryTime = System.nanoTime() - start;

            System.out.printf("%-12d | %-14s | %-14s | %-14s%n",
                    n, ms(linearTime), ms(sortTime), ms(binaryTime));
        }

        System.out.println("\nResult: Binary Search is much faster for large data,");
        System.out.println("but the data must be sorted first (sorting costs O(N log N)).");

        sc.close();
    }
}