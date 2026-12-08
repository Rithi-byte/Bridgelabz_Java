package prefixSumTwoPointer;

import java.util.*;

/*
 * Trapping Rain Water
 *
 * Given N non-negative integers representing the heights of bars (each of width 1),
 * compute how much rain water can be trapped between the bars.
 * Solve it in two ways:
 *   1. Prefix maximum and suffix maximum arrays (O(N) time, O(N) space)
 *   2. Two pointers (O(N) time, O(1) space)
 * Also display the water trapped above each bar.
 */
public class TrappingRainWater {

    // 1. water above bar i = min(tallest on the left, tallest on the right) - h[i]
    static long prefixMax(int[] h, long[] perBar) {
        int n = h.length;
        int[] leftMax = new int[n], rightMax = new int[n];
        leftMax[0] = h[0];
        for (int i = 1; i < n; i++) leftMax[i] = Math.max(leftMax[i - 1], h[i]);
        rightMax[n - 1] = h[n - 1];
        for (int i = n - 2; i >= 0; i--) rightMax[i] = Math.max(rightMax[i + 1], h[i]);

        long total = 0;
        for (int i = 0; i < n; i++) {
            perBar[i] = Math.min(leftMax[i], rightMax[i]) - h[i];
            total += perBar[i];
        }
        return total;
    }

    // 2. always move the pointer at the shorter side, since that side limits the water
    static long twoPointers(int[] h) {
        int lo = 0, hi = h.length - 1, leftMax = 0, rightMax = 0;
        long total = 0;
        while (lo < hi) {
            if (h[lo] < h[hi]) {
                if (h[lo] >= leftMax) leftMax = h[lo];
                else total += leftMax - h[lo];
                lo++;
            } else {
                if (h[hi] >= rightMax) rightMax = h[hi];
                else total += rightMax - h[hi];
                hi--;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bars: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of bars must be positive.");
            sc.close();
            return;
        }
        int[] h = new int[n];
        System.out.println("Enter " + n + " heights:");
        for (int i = 0; i < n; i++) {
            h[i] = sc.nextInt();
            if (h[i] < 0) {
                System.out.println("Heights cannot be negative.");
                sc.close();
                return;
            }
        }

        long[] perBar = new long[n];
        System.out.println("\nPrefix max method : " + prefixMax(h, perBar));
        System.out.println("Two pointer method: " + twoPointers(h));
        System.out.println("Water above each bar: " + Arrays.toString(perBar));

        sc.close();
    }
}