package timeComplexity;

import java.util.Random;
import java.util.Scanner;

/*
 * Sorting Large Data Efficiently
 *
 * Compare the performance of Bubble Sort (O(N^2)), Merge Sort (O(N log N))
 * and Quick Sort (O(N log N)) on different dataset sizes entered by the user.
 *   1. Bubble Sort: repeated swapping of adjacent elements.
 *   2. Merge Sort: divide and conquer approach (stable).
 *   3. Quick Sort: partition based approach (fast but unstable).
 * Display the time taken by each algorithm for each dataset size in a table.
 * If Bubble Sort would take too long for a dataset size, display "Unfeasible".
 */
public class SortingPerformanceComparison {

    static final int BUBBLE_LIMIT = 20_000;    // above this, bubble sort takes too long
    static final int MAX_SIZE = 10_000_000;
    static final Random RAND = new Random(42);

    // Bubble sort, stopping early if a pass makes no swaps
    static void bubbleSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t;
                    swapped = true;
                }
            }
            if (!swapped) break;               // already sorted
        }
    }

    // Merge sort with one temp array shared by every merge
    static void mergeSort(int[] a) {
        mergeSort(a, new int[a.length], 0, a.length - 1);
    }

    static void mergeSort(int[] a, int[] temp, int lo, int hi) {
        if (lo >= hi) return;
        int mid = lo + (hi - lo) / 2;
        mergeSort(a, temp, lo, mid);           // sort the left half
        mergeSort(a, temp, mid + 1, hi);       // sort the right half
        merge(a, temp, lo, mid, hi);           // merge the two sorted halves
    }

    static void merge(int[] a, int[] temp, int lo, int mid, int hi) {
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) temp[k++] = (a[i] <= a[j]) ? a[i++] : a[j++]; // <= keeps it stable
        while (i <= mid) temp[k++] = a[i++];
        while (j <= hi) temp[k++] = a[j++];
        System.arraycopy(temp, lo, a, lo, hi - lo + 1);
    }

    // Quick sort with a random pivot to avoid the O(N^2) worst case
    static void quickSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int p = partition(a, lo, hi);
        quickSort(a, lo, p - 1);
        quickSort(a, p + 1, hi);
    }

    static int partition(int[] a, int lo, int hi) {
        int r = lo + RAND.nextInt(hi - lo + 1);   // pick a random pivot
        swap(a, r, hi);                           // move it to the end
        int pivot = a[hi], i = lo - 1;
        for (int j = lo; j < hi; j++) {
            if (a[j] < pivot) swap(a, ++i, j);    // smaller elements go to the left side
        }
        swap(a, i + 1, hi);                       // put the pivot in its final place
        return i + 1;
    }

    static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }

    // Check that the result really is sorted
    static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i] < a[i - 1]) return false;
        return true;
    }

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

        System.out.printf("%n%-10s | %-22s | %-14s | %-14s%n",
                "Size (N)", "Bubble Sort", "Merge Sort", "Quick Sort");
        System.out.println("--------------------------------------------------------------------");

        for (int n : sizes) {
            int[] data = new int[n];
            for (int i = 0; i < n; i++) data[i] = RAND.nextInt();

            // Bubble sort (skipped if too large)
            String bubble;
            if (n > BUBBLE_LIMIT) {
                bubble = "Unfeasible (O(N^2))";
            } else {
                int[] a = data.clone();
                long s = System.nanoTime();
                bubbleSort(a);
                bubble = ms(System.nanoTime() - s) + (isSorted(a) ? "" : " ERROR");
            }

            // Merge sort
            int[] b = data.clone();
            long s = System.nanoTime();
            mergeSort(b);
            String merge = ms(System.nanoTime() - s) + (isSorted(b) ? "" : " ERROR");

            // Quick sort
            int[] c = data.clone();
            s = System.nanoTime();
            quickSort(c, 0, c.length - 1);
            String quick = ms(System.nanoTime() - s) + (isSorted(c) ? "" : " ERROR");

            System.out.printf("%-10d | %-22s | %-14s | %-14s%n", n, bubble, merge, quick);
        }

        System.out.println("\nResult: Bubble Sort is impractical for large datasets.");
        System.out.println("Merge Sort (stable) and Quick Sort (fastest on average) perform well.");

        sc.close();
    }
}