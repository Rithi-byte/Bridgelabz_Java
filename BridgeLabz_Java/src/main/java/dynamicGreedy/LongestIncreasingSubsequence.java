package dynamicGreedy;

import java.util.*;

/*
 * Longest Increasing Subsequence (Dynamic Programming)
 *
 * Given an array of integers, find the Longest Increasing Subsequence (LIS),
 * where each element is strictly greater than the previous one.
 *   1. Find the length and display one LIS using the O(N^2) DP approach.
 *   2. Find the length using the O(N log N) approach with binary search.
 */
public class LongestIncreasingSubsequence {

    // 2. tails[i] = smallest possible last value of an increasing subsequence of length i+1
    static int lisFast(int[] a) {
        int[] tails = new int[a.length];
        int size = 0;
        for (int x : a) {
            int lo = 0, hi = size;
            while (lo < hi) {                  // binary search for the first tail >= x
                int mid = (lo + hi) / 2;
                if (tails[mid] < x) lo = mid + 1;
                else hi = mid;
            }
            tails[lo] = x;                     // replace it, or extend the list
            if (lo == size) size++;
        }
        return size;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array must not be empty.");
            sc.close();
            return;
        }
        int[] a = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        // 1. dp[i] = length of the LIS that ends at index i
        int[] dp = new int[n];
        int[] prev = new int[n];                  // previous index in that LIS
        Arrays.fill(dp, 1);
        Arrays.fill(prev, -1);
        int bestEnd = 0;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (a[j] < a[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
            if (dp[i] > dp[bestEnd]) bestEnd = i;
        }

        // follow prev[] back to rebuild the sequence
        LinkedList<Integer> lis = new LinkedList<>();
        for (int i = bestEnd; i != -1; i = prev[i]) lis.addFirst(a[i]);

        System.out.println("\nO(N^2) length     : " + dp[bestEnd]);
        System.out.println("One LIS           : " + lis);
        System.out.println("O(N log N) length : " + lisFast(a));

        sc.close();
    }
}