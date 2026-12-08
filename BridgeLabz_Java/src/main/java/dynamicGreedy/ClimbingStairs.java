package dynamicGreedy;

import java.util.*;

/*
 * Climbing Stairs (Dynamic Programming)
 *
 * A staircase has N steps. In one move you can climb any of the step sizes
 * entered by the user (for example 1 or 2 steps). Find the number of distinct
 * ways to reach the top.
 * Solve it using:
 *   1. Recursion with memoization (top-down DP)
 *   2. Tabulation (bottom-up DP), and display the DP table
 */
public class ClimbingStairs {

    static long[] memo;

    // 1. top-down: ways(n) = sum of ways(n - s) for every allowed step size s
    static long ways(int n, int[] steps) {
        if (n == 0) return 1;                  // reached the top: one complete way
        if (memo[n] != -1) return memo[n];     // already computed
        long total = 0;
        for (int s : steps) if (n - s >= 0) total += ways(n - s, steps);
        return memo[n] = total;
    }

    // 2. bottom-up: build the answers from 0 up to n
    static long[] table(int n, int[] steps) {
        long[] dp = new long[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            for (int s : steps) if (i - s >= 0) dp[i] += dp[i - s];
        }
        return dp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of stairs: ");
        int n = sc.nextInt();
        System.out.print("How many step sizes are allowed? ");
        int k = sc.nextInt();
        int[] steps = new int[k];
        System.out.print("Enter the step sizes: ");
        for (int i = 0; i < k; i++) {
            steps[i] = sc.nextInt();
            if (steps[i] <= 0) {
                System.out.println("Step sizes must be positive.");
                sc.close();
                return;
            }
        }

        memo = new long[n + 1];
        Arrays.fill(memo, -1);

        System.out.println("\nMemoization : " + ways(n, steps) + " ways");
        long[] dp = table(n, steps);
        System.out.println("Tabulation  : " + dp[n] + " ways");
        System.out.println("DP table    : " + Arrays.toString(dp));

        sc.close();
    }
}