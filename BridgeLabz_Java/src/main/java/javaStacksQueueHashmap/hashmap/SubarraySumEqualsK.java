package javaStacksQueueHashmap.hashmap;

import java.util.*;

/*
 * Subarray Sum Equals K
 *
 * Given an array of integers (may contain negative numbers) and an integer K,
 * implement the following:
 *   1. Count the total number of subarrays whose sum is equal to K.
 *   2. Find the length of the longest subarray whose sum is equal to K.
 */
public class SubarraySumEqualsK {

    // Count subarrays using prefix sums and a frequency map
    public static int countSubarrays(int[] arr, int k) {
        Map<Integer, Integer> freq = new HashMap<>(); // prefix sum -> how many times it was seen
        freq.put(0, 1);                               // an empty prefix has sum 0
        int sum = 0, count = 0;

        for (int x : arr) {
            sum += x;
            // if (sum - k) was seen before, every such point starts a subarray with sum k
            count += freq.getOrDefault(sum - k, 0);
            freq.merge(sum, 1, Integer::sum);         // record this prefix sum
        }
        return count;
    }

    // Longest subarray using the first index of each prefix sum
    public static int longestSubarray(int[] arr, int k) {
        Map<Integer, Integer> firstIndex = new HashMap<>(); // prefix sum -> earliest index
        firstIndex.put(0, -1);                              // sum 0 before the array starts
        int sum = 0, best = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (firstIndex.containsKey(sum - k)) {
                best = Math.max(best, i - firstIndex.get(sum - k)); // length of this subarray
            }
            firstIndex.putIfAbsent(sum, i); // keep only the FIRST index so the length is longest
        }
        return best;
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
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target sum K: ");
        int k = sc.nextInt();

        int count = countSubarrays(arr, k);
        int longest = longestSubarray(arr, k);

        System.out.println("\nCount of subarrays with sum " + k + " : " + count);
        if (count == 0)
            System.out.println("No subarray has sum " + k);
        else
            System.out.println("Longest subarray length       : " + longest);

        sc.close();
    }
}