package prefixSumTwoPointer;

import java.util.*;

/*
 * Container With Most Water
 *
 * Given N vertical lines where line i has height h[i], choose two lines that,
 * together with the x-axis, form a container holding the most water.
 * Water held = min(h[left], h[right]) * (right - left).
 *   1. Solve it in O(N) using two pointers.
 *   2. Display the maximum water and the indices of the two lines.
 * N must be at least 2.
 */
public class ContainerWithMostWater {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of lines: ");
        int n = sc.nextInt();
        if (n < 2) {
            System.out.println("Need at least 2 lines.");
            sc.close();
            return;
        }
        int[] h = new int[n];
        System.out.println("Enter " + n + " heights:");
        for (int i = 0; i < n; i++) h[i] = sc.nextInt();

        int lo = 0, hi = n - 1;
        long best = 0;
        int bestL = 0, bestR = n - 1;

        while (lo < hi) {
            long area = (long) Math.min(h[lo], h[hi]) * (hi - lo);
            if (area > best) {
                best = area;
                bestL = lo;
                bestR = hi;
            }
            // move the shorter line; moving the taller one can never give more water
            if (h[lo] < h[hi]) lo++;
            else hi--;
        }

        System.out.println("\nMaximum water : " + best);
        System.out.println("Between lines : index " + bestL + " (height " + h[bestL]
                + ") and index " + bestR + " (height " + h[bestR] + ")");

        sc.close();
    }
}