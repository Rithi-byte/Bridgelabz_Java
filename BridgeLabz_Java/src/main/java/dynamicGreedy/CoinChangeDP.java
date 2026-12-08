package dynamicGreedy;

import java.util.*;

/*
 * Coin Change (Dynamic Programming)
 *
 * Given coin denominations (unlimited supply of each) and a target amount:
 *   1. Find the minimum number of coins needed to make the amount, and display
 *      the coins used.
 *   2. Find the total number of different combinations that make the amount
 *      (order of coins does not matter).
 * If the amount cannot be made, display -1 for the minimum.
 */
public class CoinChangeDP {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of coin types: ");
        int k = sc.nextInt();
        int[] coins = new int[k];
        System.out.print("Enter coin values: ");
        for (int i = 0; i < k; i++) coins[i] = sc.nextInt();
        System.out.print("Enter amount: ");
        int amount = sc.nextInt();

        // 1. minimum coins: min[a] = fewest coins that make amount a
        int INF = Integer.MAX_VALUE;
        int[] min = new int[amount + 1];
        int[] lastCoin = new int[amount + 1];      // the coin used last, for rebuilding the answer
        Arrays.fill(min, INF);
        min[0] = 0;
        for (int a = 1; a <= amount; a++) {
            for (int c : coins) {
                if (c <= a && min[a - c] != INF && min[a - c] + 1 < min[a]) {
                    min[a] = min[a - c] + 1;
                    lastCoin[a] = c;
                }
            }
        }

        // 2. number of combinations: coins in the outer loop so order doesn't matter
        long[] ways = new long[amount + 1];
        ways[0] = 1;
        for (int c : coins) {
            for (int a = c; a <= amount; a++) ways[a] += ways[a - c];
        }

        if (min[amount] == INF) {
            System.out.println("\nMinimum coins : -1 (amount cannot be made)");
        } else {
            List<Integer> used = new ArrayList<>();
            for (int a = amount; a > 0; a -= lastCoin[a]) used.add(lastCoin[a]);
            used.sort(Collections.reverseOrder());
            System.out.println("\nMinimum coins : " + min[amount] + " -> " + used);
        }
        System.out.println("Combinations  : " + ways[amount]);

        sc.close();
    }
}