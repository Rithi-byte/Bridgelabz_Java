package javaMixedProblems.linearBinarySearch;
/**
 *
 * A bitonic array first strictly increases and then strictly decreases.
 * Example: [1, 3, 8, 12, 4, 2]
 * Implement the following:
 *   1. Find the peak (maximum) element using Linear Search.
 *   2. Find the peak (maximum) element using Binary Search.
 *   3. Search for a target element and return its index (or -1 if not found)
 *      in O(log n) time.
 */
public class BitonicArraySearch {

    // 1. Linear search for the peak: the first element bigger than its next one
    static int peakLinear(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] > a[i + 1]) return i; // the values start falling here
        }
        return a.length - 1;               // the array only increases
    }

    // 2. Binary search for the peak
    static int peakBinary(int[] a) {
        int lo = 0, hi = a.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] < a[mid + 1])
                lo = mid + 1;   // still going up, so the peak is on the right
            else
                hi = mid;       // going down, so mid could be the peak
        }
        return lo;              // lo == hi is the peak
    }

    // Binary search that works for both ascending and descending parts
    static int binarySearch(int[] a, int lo, int hi, int target, boolean ascending) {
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == target) return mid;

            if (ascending) {
                if (a[mid] < target) lo = mid + 1; // normal ascending rule
                else hi = mid - 1;
            } else {
                if (a[mid] > target) lo = mid + 1; // the rule is reversed for descending
                else hi = mid - 1;
            }
        }
        return -1;
    }

    // 3. Search the target: find the peak, then search both sides
    static int search(int[] a, int target) {
        int peak = peakBinary(a);
        int idx = binarySearch(a, 0, peak, target, true);            // increasing part
        if (idx != -1) return idx;
        return binarySearch(a, peak + 1, a.length - 1, target, false); // decreasing part
    }

    // Run every operation on one array
    static void solve(int[] a, int... targets) {
        System.out.println("Array: " + java.util.Arrays.toString(a));
        int pl = peakLinear(a), pb = peakBinary(a);
        System.out.println("  Peak (linear) : index " + pl + ", value " + a[pl]);
        System.out.println("  Peak (binary) : index " + pb + ", value " + a[pb]);
        for (int t : targets) {
            System.out.println("  Search " + t + " -> index " + search(a, t));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        solve(new int[]{1, 3, 8, 12, 4, 2}, 4, 3, 7);
        solve(new int[]{2, 5, 9, 15, 20, 18, 10, 6, 1}, 10, 1, 2);
        solve(new int[]{1, 2, 3}, 3);   // only increasing, so the peak is the last element
    }
}