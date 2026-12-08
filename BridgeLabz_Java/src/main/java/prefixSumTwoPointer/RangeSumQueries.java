package prefixSumTwoPointer;

import java.util.*;

/*
 * Range Sum Queries using Prefix Sum
 *
 * Given an array of N integers and Q queries, each query gives two indices L and R
 * (0-based, inclusive). For each query, display the sum of elements from L to R.
 *   1. Build a prefix sum array so each query is answered in O(1) time.
 *   2. Display the prefix sum array.
 *   3. If a query has invalid indices, display an error for that query.
 */
public class RangeSumQueries {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        // prefix[i] = sum of the first i elements, so prefix[0] = 0
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + a[i];
        System.out.println("Prefix sums: " + Arrays.toString(prefix));

        System.out.print("Enter number of queries: ");
        int q = sc.nextInt();
        for (int i = 1; i <= q; i++) {
            System.out.print("Query " + i + " (L R): ");
            int l = sc.nextInt(), r = sc.nextInt();
            if (l < 0 || r >= n || l > r) {
                System.out.println("  Invalid range");
                continue;
            }
            // sum(L..R) = prefix[R+1] - prefix[L]
            System.out.println("  Sum = " + (prefix[r + 1] - prefix[l]));
        }

        sc.close();
    }
}