package heapsAndPriorityQueue;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;

/*
 * Sort a K-Sorted (Nearly Sorted) Array
 *
 * Given an array where every element is at most K positions away from its
 * correct position in the sorted array, sort the array using a PriorityQueue
 * in O(n log k) time.
 * K is entered by the user and must be a non-negative number.
 */
public class SortKSortedArray {

    static int[] sortK(int[] arr, int k) {
        int n = arr.length;
        k = Math.min(k, n - 1);                    // K cannot be bigger than n - 1
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int[] result = new int[n];
        int idx = 0;

        // the smallest value must be within the first k + 1 elements
        for (int i = 0; i <= k; i++) pq.offer(arr[i]);

        // for each new element, the heap's minimum is the next sorted value
        for (int i = k + 1; i < n; i++) {
            result[idx++] = pq.poll();
            pq.offer(arr[i]);
        }

        // empty whatever is left in the heap
        while (!pq.isEmpty()) result[idx++] = pq.poll();
        return result;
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

        System.out.print("Enter K (max distance from the sorted position): ");
        int k = sc.nextInt();
        if (k < 0) {
            System.out.println("K cannot be negative.");
            sc.close();
            return;
        }

        System.out.println("\nOriginal : " + Arrays.toString(arr));
        System.out.println("Sorted   : " + Arrays.toString(sortK(arr, k)));

        sc.close();
    }
}