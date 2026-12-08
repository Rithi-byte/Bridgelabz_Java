package javaSorting;
/**
 *
 * An inversion is a pair of indices (i, j) such that i < j and arr[i] > arr[j].
 * Given an array of integers, implement the following:
 *   1. Count the number of inversions using the Brute Force approach.
 *   2. Count the number of inversions using Merge Sort.
 *   3. Display the sorted array.
 */
public class CountInversions {

    // 1. Brute force: check every pair
    static long countBrute(int[] arr) {
        long count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) count++; // pair out of order
            }
        }
        return count;
    }

    // 2. Merge sort that also counts inversions
    static long mergeSort(int[] arr, int lo, int hi) {
        if (lo >= hi) return 0;                 // a single element has no inversions
        int mid = lo + (hi - lo) / 2;
        long count = 0;
        count += mergeSort(arr, lo, mid);       // inversions inside the left half
        count += mergeSort(arr, mid + 1, hi);   // inversions inside the right half
        count += merge(arr, lo, mid, hi);       // inversions across the two halves
        return count;
    }

    // Merge two sorted halves and count the cross inversions
    static long merge(int[] arr, int lo, int mid, int hi) {
        int[] temp = new int[hi - lo + 1];
        int i = lo, j = mid + 1, k = 0;
        long count = 0;

        while (i <= mid && j <= hi) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
                count += (mid - i + 1);   // arr[i..mid] are all bigger than arr[j]
            }
        }
        while (i <= mid) temp[k++] = arr[i++]; // copy what is left of the left half
        while (j <= hi) temp[k++] = arr[j++];  // copy what is left of the right half

        System.arraycopy(temp, 0, arr, lo, temp.length); // write back into the original
        return count;
    }

    // Run both methods on one array
    static void solve(int[] arr) {
        System.out.println("Array: " + java.util.Arrays.toString(arr));
        System.out.println("  Brute force inversions : " + countBrute(arr));
        int[] copy = arr.clone();                      // keep the original unchanged
        System.out.println("  Merge sort inversions  : " + mergeSort(copy, 0, copy.length - 1));
        System.out.println("  Sorted array           : " + java.util.Arrays.toString(copy));
        System.out.println();
    }

    public static void main(String[] args) {
        solve(new int[]{8, 4, 2, 1});     // fully reversed
        solve(new int[]{2, 4, 1, 3, 5});
        solve(new int[]{1, 2, 3});        // already sorted
    }
}
