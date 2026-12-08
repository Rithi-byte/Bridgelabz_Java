package javaStacksQueueHashmap.stacksQueues;

import java.util.*;

/*
 * Sliding Window Maximum
 *
 * Given an array of integers and a window size K, a window of size K slides
 * from the left end of the array to the right end, one position at a time.
 * Find the maximum element in every window.
 * Solve it using:
 *   1. Brute Force approach
 *   2. Deque approach in O(n) time
 * If K is less than 1 or greater than the array size, display an error message.
 */
public class SlidingWindowMaximum {

    // 1. Brute force: scan every window fully
    public static int[] maxSlidingWindowBrute(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {          // i = start of the window
            int max = nums[i];
            for (int j = i; j < i + k; j++) {
                max = Math.max(max, nums[j]);       // largest value in nums[i..i+k-1]
            }
            result[i] = max;
        }
        return result;
    }

    // 2. Deque: store indices whose values are in decreasing order
    public static int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;

        int[] result = new int[n - k + 1];          // there are n - k + 1 windows

        Deque<Integer> deque = new ArrayDeque<>();  // the front always holds the index of the window maximum

        for (int i = 0; i < n; i++) {

            // remove indices that have slid out of the current window
            while (!deque.isEmpty() &&
                    deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            // remove smaller values from the back; they can never be a maximum again
            while (!deque.isEmpty() &&
                    nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);                     // add the current index

            // the first full window ends at index k - 1
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // read the array
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            sc.close();
            return;
        }

        int[] nums = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        // read and check the window size
        System.out.print("Enter window size K: ");
        int k = sc.nextInt();
        if (k < 1 || k > n) {
            System.out.println("Invalid window size. K must be between 1 and " + n + ".");
            sc.close();
            return;
        }

        int[] brute = maxSlidingWindowBrute(nums, k);
        int[] fast = maxSlidingWindow(nums, k);

        // print every window with its maximum
        System.out.println("\nWindow -> Maximum");
        for (int i = 0; i < fast.length; i++) {
            int[] window = Arrays.copyOfRange(nums, i, i + k);
            System.out.println(Arrays.toString(window) + " -> " + fast[i]);
        }

        System.out.println("\nBrute force result : " + Arrays.toString(brute));
        System.out.println("Deque result       : " + Arrays.toString(fast));

        sc.close();
    }
}