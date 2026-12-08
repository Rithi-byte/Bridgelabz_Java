package javaSorting;
/*
 * Sorting Question - Sort an Array of 0s, 1s and 2s
 *
 * Given an array containing only 0s, 1s and 2s, sort it in ascending order
 * without using any built-in sort function.
 * Solve it using:
 *   1. Counting Sort (two passes)
 *   2. Dutch National Flag Algorithm (single pass, in-place)
 */
public class SortZeroOneTwo {

    // 1. Counting sort: count each value, then rewrite the array
    static void countingSort(int[] arr) {
        int[] count = new int[3];             // count[0], count[1], count[2]
        for (int x : arr) count[x]++;         // first pass: count

        int idx = 0;
        for (int v = 0; v <= 2; v++) {        // second pass: overwrite in order
            for (int c = 0; c < count[v]; c++) arr[idx++] = v;
        }
    }

    // 2. Dutch National Flag: three pointers, one pass
    static void dutchFlag(int[] arr) {
        int low = 0, mid = 0, high = arr.length - 1;
        while (mid <= high) {
            if (arr[mid] == 0) {
                swap(arr, low++, mid++);   // put the 0 in the left zone
            } else if (arr[mid] == 1) {
                mid++;                     // 1 is already in the middle zone
            } else {
                swap(arr, mid, high--);    // put the 2 in the right zone; don't move mid yet
            }
        }
    }

    // Swap two positions in the array
    static void swap(int[] arr, int i, int j) {
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    // Run both methods on one array
    static void solve(int[] arr) {
        System.out.println("Array: " + java.util.Arrays.toString(arr));

        int[] a1 = arr.clone();
        countingSort(a1);
        System.out.println("  Counting sort : " + java.util.Arrays.toString(a1));

        int[] a2 = arr.clone();
        dutchFlag(a2);
        System.out.println("  Dutch flag    : " + java.util.Arrays.toString(a2));
        System.out.println();
    }

    public static void main(String[] args) {
        solve(new int[]{2, 0, 2, 1, 1, 0});
        solve(new int[]{2, 0, 1});
        solve(new int[]{1, 1, 1});
    }
}