package heapsAndPriorityQueue;

import java.util.Arrays;
import java.util.Scanner;

/*
 * Heap Sort
 *
 * Given an array of integers entered by the user, sort it using Heap Sort.
 *   1. Build a heap from the array and display it.
 *   2. Sort the array in ascending order (using a Max Heap).
 *   3. Sort the array in descending order (using a Min Heap).
 * Do not use any built-in sorting method.
 */
public class HeapSort {

    // Move element i down so the subtree rooted at i is a valid heap
    // maxHeap = true builds a max heap, false builds a min heap
    static void heapify(int[] a, int n, int i, boolean maxHeap) {
        int target = i;
        int l = 2 * i + 1, r = 2 * i + 2;

        if (l < n && (maxHeap ? a[l] > a[target] : a[l] < a[target])) target = l;
        if (r < n && (maxHeap ? a[r] > a[target] : a[r] < a[target])) target = r;

        if (target != i) {
            int t = a[i]; a[i] = a[target]; a[target] = t;
            heapify(a, n, target, maxHeap);       // keep fixing further down
        }
    }

    // 1. Build a heap: heapify every non-leaf node, from the bottom up
    static void buildHeap(int[] a, boolean maxHeap) {
        for (int i = a.length / 2 - 1; i >= 0; i--) heapify(a, a.length, i, maxHeap);
    }

    // 2 and 3. Heap sort: move the root to the end, shrink the heap, then heapify again
    static void heapSort(int[] a, boolean ascending) {
        buildHeap(a, ascending);                  // ascending needs a max heap
        for (int end = a.length - 1; end > 0; end--) {
            int t = a[0]; a[0] = a[end]; a[end] = t;  // root goes to its final position
            heapify(a, end, 0, ascending);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int[] maxHeap = arr.clone();
        buildHeap(maxHeap, true);
        System.out.println("\nMax heap  : " + Arrays.toString(maxHeap));

        int[] asc = arr.clone();
        heapSort(asc, true);
        System.out.println("Ascending : " + Arrays.toString(asc));

        int[] desc = arr.clone();
        heapSort(desc, false);
        System.out.println("Descending: " + Arrays.toString(desc));

        sc.close();
    }
}