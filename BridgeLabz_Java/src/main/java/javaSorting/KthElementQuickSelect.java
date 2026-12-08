package javaSorting;
/*
 * Sorting Question : Kth Smallest and Kth Largest Element using Quick Sort
 *
 * Given an unsorted array of distinct integers and a number K, implement the following:
 *   1. Sort the array using Quick Sort.
 *   2. Find the Kth smallest element using QuickSelect (without fully sorting).
 *   3. Find the Kth largest element using QuickSelect.
 * If K is out of range, display an error message.
 */
public class KthElementQuickSelect {

    // Lomuto partition: last element is the pivot; returns the pivot's final index
    static int partition(int[] a, int lo, int hi) {
        int pivot = a[hi];
        int i = lo - 1;                    // end of the "smaller than pivot" zone
        for (int j = lo; j < hi; j++) {
            if (a[j] < pivot) {
                i++;
                swap(a, i, j);             // move the smaller element into the zone
            }
        }
        swap(a, i + 1, hi);                // put the pivot just after the zone
        return i + 1;
    }

    // 1. Quick sort: partition, then sort both sides
    static void quickSort(int[] a, int lo, int hi) {
        if (lo < hi) {
            int p = partition(a, lo, hi);
            quickSort(a, lo, p - 1);       // left of the pivot
            quickSort(a, p + 1, hi);       // right of the pivot
        }
    }

    // QuickSelect: only go into the side that contains the wanted index
    static int quickSelect(int[] a, int targetIndex) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int p = partition(a, lo, hi);
            if (p == targetIndex) return a[p]; // the pivot landed exactly at the index
            if (p < targetIndex) lo = p + 1;   // the answer is on the right side
            else hi = p - 1;                   // the answer is on the left side
        }
        return -1;
    }

    // 2. Kth smallest sits at index k-1 of the sorted array
    static int kthSmallest(int[] arr, int k) {
        return quickSelect(arr.clone(), k - 1); // clone so the original stays the same
    }

    // 3. Kth largest sits at index n-k of the sorted array
    static int kthLargest(int[] arr, int k) {
        return quickSelect(arr.clone(), arr.length - k);
    }

    // Swap two positions in the array
    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    // Run every operation for one value of K
    static void solve(int[] arr, int k) {
        System.out.println("Array: " + java.util.Arrays.toString(arr) + ", K = " + k);
        if (k < 1 || k > arr.length) {         // check that K is valid
            System.out.println("  Invalid K\n");
            return;
        }
        int[] sorted = arr.clone();
        quickSort(sorted, 0, sorted.length - 1);
        System.out.println("  Quick sorted    : " + java.util.Arrays.toString(sorted));
        System.out.println("  " + k + "th smallest    : " + kthSmallest(arr, k));
        System.out.println("  " + k + "th largest     : " + kthLargest(arr, k));
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {7, 10, 4, 3, 20, 15};
        solve(arr, 3);
        solve(arr, 2);
        solve(arr, 9);   // out of range
    }
}