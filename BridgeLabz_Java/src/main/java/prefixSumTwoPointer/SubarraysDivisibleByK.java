package prefixSumTwoPointer;

import java.util.*;

/*
 * Count Subarrays with Sum Divisible by K
 *
 * Given an array of integers (may include negative numbers) and an integer K,
 * count the number of non-empty subarrays whose sum is divisible by K.
 *   1. Solve it in O(N) using prefix sums and a remainder frequency map.
 *   2. Verify the answer using a brute force O(N^2) approach (for N up to 2000).
 * K must be a positive integer.
 */
public class SubarraysDivisibleByK {

    static long countPrefix(int[] a, int k) {
        Map<Integer, Integer> freq = new HashMap<>();   // remainder -> how many prefixes had it
        freq.put(0, 1);                                 // the empty prefix has remainder 0
        long count = 0;
        int sum = 0;
        for (int x : a) {
            sum = ((sum + x) % k + k) % k;              // keep the remainder between 0 and k-1, even for negatives
            // two prefixes with the same remainder enclose a subarray divisible by k
            count += freq.getOrDefault(sum, 0);
            freq.merge(sum, 1, Integer::sum);
        }
        return count;
    }

    static long countBrute(int[] a, int k) {
        long count = 0;
        for (int i = 0; i < a.length; i++) {
            long sum = 0;
            for (int j = i; j < a.length; j++) {
                sum += a[j];
                if (sum % k == 0) count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter K: ");
        int k = sc.nextInt();
        if (k <= 0) {
            System.out.println("K must be positive.");
            sc.close();
            return;
        }

        System.out.println("\nPrefix sum + map : " + countPrefix(a, k));
        if (n <= 2000) System.out.println("Brute force      : " + countBrute(a, k));

        sc.close();
    }
}