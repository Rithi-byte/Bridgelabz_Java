package dynamicGreedy;

import java.util.*;

/*
 * Longest Common Subsequence (Dynamic Programming)
 *
 * Given two strings, find the length of their Longest Common Subsequence (LCS)
 * and display one LCS.
 * A subsequence keeps the order of characters but does not need to be contiguous.
 * Example: LCS of "AGGTAB" and "GXTXAYB" is "GTAB" (length 4).
 */
public class LongestCommonSubsequence {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String a = sc.nextLine();
        System.out.print("Enter second string: ");
        String b = sc.nextLine();

        int n = a.length(), m = b.length();
        // dp[i][j] = LCS length of the first i chars of a and the first j chars of b
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;                  // characters match
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);  // drop one character
                }
            }
        }

        // rebuild the LCS by walking back from dp[n][m]
        StringBuilder lcs = new StringBuilder();
        int i = n, j = m;
        while (i > 0 && j > 0) {
            if (a.charAt(i - 1) == b.charAt(j - 1)) {
                lcs.append(a.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        System.out.println("\nLCS length : " + dp[n][m]);
        System.out.println("LCS        : " + (lcs.length() == 0 ? "(none)" : lcs.reverse()));

        sc.close();
    }
}