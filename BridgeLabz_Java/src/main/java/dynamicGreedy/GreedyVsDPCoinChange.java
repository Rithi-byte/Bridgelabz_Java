package dynamicGreedy;

import java.util.*;

/*
 * Greedy vs Dynamic Programming - Coin Change
 *
 * Given coin denominations and an amount, find the coins needed to make the amount:
 *   1. Using the Greedy approach: always take the largest coin that fits.
 *   2. Using Dynamic Programming: find the true minimum number of coins.
 * Display the coins chosen by each approach and state whether the greedy answer
 * is optimal. If greedy cannot make the amount at all, say so.
 * Example: coins {1, 3, 4}, amount 6 -> greedy gives 4+1+1 (3 coins),
 *          but the optimal answer is 3+3 (2 coins).
 */
public class GreedyVsDPCoinChange {

    // 1. greedy: largest coin first
    static List<Integer> greedy(int[] coins, int amount) {
        int[] sorted = coins.clone();
        Arrays.sort(sorted);
        List<Integer> used = new ArrayList<>();
        for (int i = sorted.length - 1; i >= 0 && amount > 0; i--) {
            while (sorted[i] <= amount) {      // use this coin as many times as it fits
                used.add(sorted[i]);
                amount -= sorted[i];
            }
        }
        return amount == 0 ? used : null;      // null = greedy got stuck
    }

    // 2. DP: guaranteed minimum
    static List<Integer> dp(int[] coins, int amount) {
        int INF = Integer.MAX_VALUE;
        int[] min = new int[amount + 1];
        int[] last = new int[amount + 1];
        Arrays.fill(min, INF);
        min[0] = 0;
        for (int a = 1; a <= amount; a++) {
            for (int c : coins) {
                if (c <= a && min[a - c] != INF && min[a - c] + 1 < min[a]) {
                    min[a] = min[a - c] + 1;
                    last[a] = c;
                }
            }
        }
        if (min[amount] == INF) return null;
        List<Integer> used = new ArrayList<>();
        for (int a = amount; a > 0; a -= last[a]) used.add(last[a]);
        used.sort(Collections.reverseOrder());
        return used;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of coin types: ");
        int k = sc.nextInt();
        int[] coins = new int[k];
        System.out.print("Enter coin values: ");
        for (int i = 0; i < k; i++) coins[i] = sc.nextInt();
        System.out.print("Enter amount: ");
        int amount = sc.nextInt();

        List<Integer> g = greedy(coins, amount);
        List<Integer> d = dp(coins, amount);

        System.out.println("\nGreedy : " + (g == null ? "cannot make the amount" : g.size() + " coins " + g));
        System.out.println("DP     : " + (d == null ? "cannot make the amount" : d.size() + " coins " + d));

        if (d == null) System.out.println("The amount cannot be made with these coins.");
        else if (g != null && g.size() == d.size()) System.out.println("Greedy is optimal for this case.");
        else System.out.println("Greedy is NOT optimal for this case - DP is needed.");

        sc.close();
    }
}