package javaMixedProblems.linearBinarySearch;
/**
 * Given two sorted arrays A and B of sizes m and n, find the median of the
 * combined sorted array without actually creating the merged array.
 * Solve it using:
 *   1. Linear approach (merge-style traversal) in O(m + n) time
 *   2. Binary Search approach in O(log(min(m, n))) time
 * Either array may be empty.
 */
public class MedianOfTwoSortedArrays {

    // 1. Linear approach: walk both arrays like a merge until we reach the middle
    static double medianLinear(int[] a, int[] b) {
        int m = a.length, n = b.length;
        int i = 0, j = 0;
        int prev = 0, curr = 0;
        for (int k = 0; k <= (m + n) / 2; k++) {
            prev = curr;                                // remember the previous element
            if (i < m && (j >= n || a[i] <= b[j]))
                curr = a[i++];                          // take the next element from a
            else
                curr = b[j++];                          // take the next element from b
        }
        if ((m + n) % 2 == 0) return (prev + curr) / 2.0; // even total: average of the middle two
        return curr;                                       // odd total: the middle element
    }

    // 2. Binary search approach: search for the correct partition in the smaller array
    static double medianBinary(int[] a, int[] b) {
        if (a.length > b.length) return medianBinary(b, a); // always binary search the smaller array

        int m = a.length, n = b.length;
        int half = (m + n + 1) / 2;   // number of elements in the left half
        int lo = 0, hi = m;

        while (lo <= hi) {
            int i = (lo + hi) / 2;    // elements taken from a
            int j = half - i;         // elements taken from b

            // border values (use MIN/MAX when the partition is at an edge)
            int aLeft  = (i == 0) ? Integer.MIN_VALUE : a[i - 1];
            int aRight = (i == m) ? Integer.MAX_VALUE : a[i];
            int bLeft  = (j == 0) ? Integer.MIN_VALUE : b[j - 1];
            int bRight = (j == n) ? Integer.MAX_VALUE : b[j];

            if (aLeft <= bRight && bLeft <= aRight) {        // correct partition found
                if ((m + n) % 2 == 0)
                    return (Math.max(aLeft, bLeft) + Math.min(aRight, bRight)) / 2.0;
                return Math.max(aLeft, bLeft);
            } else if (aLeft > bRight) {
                hi = i - 1;           // took too many from a, so move left
            } else {
                lo = i + 1;           // took too few from a, so move right
            }
        }
        return -1; // never reached when both inputs are sorted
    }

    // Run both methods on one pair of arrays
    static void solve(int[] a, int[] b) {
        System.out.println("A = " + java.util.Arrays.toString(a) + ", B = " + java.util.Arrays.toString(b));
        System.out.println("  Linear median : " + medianLinear(a, b));
        System.out.println("  Binary median : " + medianBinary(a, b));
    }

    public static void main(String[] args) {
        solve(new int[]{1, 3, 8}, new int[]{7, 9, 10, 11}); // odd total
        solve(new int[]{1, 2}, new int[]{3, 4});            // even total
        solve(new int[]{}, new int[]{5});                   // one empty array
    }
}