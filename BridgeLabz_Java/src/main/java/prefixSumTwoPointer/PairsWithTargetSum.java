package prefixSumTwoPointer;

import java.util.*;

/*
 * Find All Pairs with a Given Sum using Two Pointers
 *
 * Given an array of integers and a target sum:
 *   1. Sort the array.
 *   2. Using two pointers (one at the start, one at the end), find all
 *      unique pairs whose sum equals the target.
 *   3. Display the sorted array, each pair, and the number of pairs.
 * The same pair of values must not be displayed twice.
 */
public class PairsWithTargetSum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter target sum: ");
        long target = sc.nextLong();

        Arrays.sort(a);
        System.out.println("\nSorted: " + Arrays.toString(a));

        int lo = 0, hi = n - 1, count = 0;
        while (lo < hi) {
            long sum = (long) a[lo] + a[hi];
            if (sum == target) {
                System.out.println("  (" + a[lo] + ", " + a[hi] + ")");
                count++;
                lo++;
                hi--;
                // skip repeated values so the same pair isn't printed again
                while (lo < hi && a[lo] == a[lo - 1]) lo++;
                while (lo < hi && a[hi] == a[hi + 1]) hi--;
            } else if (sum < target) {
                lo++;          // need a bigger sum
            } else {
                hi--;          // need a smaller sum
            }
        }
        System.out.println("Pairs found: " + count);

        sc.close();
    }
}