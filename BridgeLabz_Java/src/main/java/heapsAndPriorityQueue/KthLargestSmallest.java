package heapsAndPriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

/*
 * Kth Largest and Kth Smallest Element using Heaps
 *
 * Given an array of integers and a number K, implement the following
 * using PriorityQueue:
 *   1. Find the Kth largest element using a Min Heap of size K.
 *   2. Find the Kth smallest element using a Max Heap of size K.
 * If K is out of range, display an error message.
 */
public class KthLargestSmallest {

    // 1. Keep the K largest values in a min heap; its root is the Kth largest
    static int kthLargest(int[] arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int x : arr) {
            minHeap.offer(x);
            if (minHeap.size() > k) minHeap.poll();   // drop the smallest value
        }
        return minHeap.peek();
    }

    // 2. Keep the K smallest values in a max heap; its root is the Kth smallest
    static int kthSmallest(int[] arr, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int x : arr) {
            maxHeap.offer(x);
            if (maxHeap.size() > k) maxHeap.poll();   // drop the largest value
        }
        return maxHeap.peek();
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

        System.out.print("Enter K: ");
        int k = sc.nextInt();
        if (k < 1 || k > n) {
            System.out.println("Invalid K. It must be between 1 and " + n + ".");
            sc.close();
            return;
        }

        System.out.println("\nKth (" + k + ") largest  : " + kthLargest(arr, k));
        System.out.println("Kth (" + k + ") smallest : " + kthSmallest(arr, k));

        sc.close();
    }
}