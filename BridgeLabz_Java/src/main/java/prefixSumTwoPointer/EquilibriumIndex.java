package prefixSumTwoPointer;

import java.util.*;

/*
 * Equilibrium Index of an Array
 *
 * An equilibrium index is an index i where the sum of elements before i is equal
 * to the sum of elements after i (the element at i is not included in either sum).
 * Given an array of integers, find all equilibrium indices in O(N) time.
 * If none exist, display a suitable message.
 */
public class EquilibriumIndex {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        long total = 0;
        for (int x : a) total += x;

        List<Integer> result = new ArrayList<>();
        long left = 0;                                  // running sum of elements before i
        for (int i = 0; i < n; i++) {
            long right = total - left - a[i];           // sum of elements after i
            if (left == right) result.add(i);
            left += a[i];
        }

        if (result.isEmpty()) System.out.println("No equilibrium index found.");
        else System.out.println("Equilibrium indices: " + result);

        sc.close();
    }
}