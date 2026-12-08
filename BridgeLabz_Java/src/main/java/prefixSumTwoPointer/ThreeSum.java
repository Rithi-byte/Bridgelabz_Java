package prefixSumTwoPointer;

import java.util.*;

/*
 * Three Sum - Find All Unique Triplets with a Given Sum
 *
 * Given an array of integers and a target value, find all unique triplets
 * (a, b, c) such that a + b + c = target.
 *   1. Sort the array, fix one element, and use two pointers for the other two.
 *   2. The same triplet of values must not be displayed twice.
 *   3. Display each triplet and the total count.
 */
public class ThreeSum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter target: ");
        long target = sc.nextLong();

        Arrays.sort(a);
        List<String> triplets = new ArrayList<>();

        for (int i = 0; i < n - 2; i++) {
            if (i > 0 && a[i] == a[i - 1]) continue;     // skip the same first value
            int lo = i + 1, hi = n - 1;
            while (lo < hi) {
                long sum = (long) a[i] + a[lo] + a[hi];
                if (sum == target) {
                    triplets.add("[" + a[i] + ", " + a[lo] + ", " + a[hi] + "]");
                    lo++;
                    hi--;
                    while (lo < hi && a[lo] == a[lo - 1]) lo++;   // skip duplicates
                    while (lo < hi && a[hi] == a[hi + 1]) hi--;
                } else if (sum < target) {
                    lo++;
                } else {
                    hi--;
                }
            }
        }

        System.out.println("\nSorted: " + Arrays.toString(a));
        if (triplets.isEmpty()) System.out.println("No triplets found.");
        for (String t : triplets) System.out.println("  " + t);
        System.out.println("Total triplets: " + triplets.size());

        sc.close();
    }
}