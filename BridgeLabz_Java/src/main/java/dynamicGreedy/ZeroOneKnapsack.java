package dynamicGreedy;

import java.util.*;

/*
 * 0/1 Knapsack Problem (Dynamic Programming)
 *
 * Given N items, each with a weight and a value, and a knapsack with capacity W,
 * choose items to maximize the total value without exceeding the capacity.
 * Each item can be taken at most once (it cannot be split).
 *   1. Find the maximum value using a DP table.
 *   2. Display which items were chosen, their total weight and total value.
 */
public class ZeroOneKnapsack {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        int[] wt = new int[n], val = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Item " + (i + 1) + " (weight value): ");
            wt[i] = sc.nextInt();
            val[i] = sc.nextInt();
        }
        System.out.print("Enter knapsack capacity: ");
        int W = sc.nextInt();

        // dp[i][w] = best value using the first i items with capacity w
        int[][] dp = new int[n + 1][W + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                dp[i][w] = dp[i - 1][w];                                   // skip item i
                if (wt[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - wt[i - 1]] + val[i - 1]); // take item i
                }
            }
        }

        // walk back through the table to find which items were taken
        List<Integer> chosen = new ArrayList<>();
        int w = W, totalWeight = 0;
        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {     // the value changed, so item i was taken
                chosen.add(i);
                w -= wt[i - 1];
                totalWeight += wt[i - 1];
            }
        }
        Collections.reverse(chosen);

        System.out.println("\nMaximum value : " + dp[n][W]);
        System.out.println("Items chosen  : " + chosen);
        System.out.println("Total weight  : " + totalWeight + " / " + W);

        sc.close();
    }
}