package javaStacksQueueHashmap.stacksQueues;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

/*
 * Stock Span Problem
 *
 * Given the daily prices of a stock for N days, find the span of the stock's price
 * for every day.
 * The span of a day is the number of consecutive days, ending with that day and
 * going backwards, on which the price was less than or equal to that day's price.
 * Solve it using:
 *   1. Brute Force approach
 *   2. Stack approach in O(n) time
 */
public class StockSpan {

    // 1. Brute force: walk back from each day while the prices are <= today's price
    public static int[] calculateSpanBrute(int[] prices) {
        int n = prices.length;
        int[] span = new int[n];

        for (int i = 0; i < n; i++) {
            int count = 1;                          // today always counts
            int j = i - 1;
            while (j >= 0 && prices[j] <= prices[i]) {
                count++;                            // this earlier day is also covered
                j--;
            }
            span[i] = count;
        }
        return span;
    }

    // 2. Stack: keep indices of days whose prices are in decreasing order
    public static int[] calculateSpan(int[] prices) {

        int n = prices.length;

        int[] span = new int[n];

        Stack<Integer> st = new Stack<>();          // top = the nearest earlier day not yet beaten

        for (int i = 0; i < n; i++) {

            // pop days with a smaller or equal price; they fall inside today's span
            while (!st.isEmpty() &&
                    prices[st.peek()] <= prices[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                span[i] = i + 1;                    // no bigger price before, so the span covers every day so far
            } else {
                span[i] = i - st.peek();            // distance to the previous bigger price
            }

            st.push(i);                             // today may block the span of later days
        }

        return span;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of days must be positive.");
            sc.close();
            return;
        }

        int[] prices = new int[n];
        System.out.println("Enter the stock price for each day:");
        for (int i = 0; i < n; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            prices[i] = sc.nextInt();
        }

        int[] brute = calculateSpanBrute(prices);
        int[] span = calculateSpan(prices);

        // print a day-by-day table
        System.out.println("\nDay | Price | Span");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-3d | %-5d | %d%n", i + 1, prices[i], span[i]);
        }

        System.out.println("\nBrute force spans : " + Arrays.toString(brute));
        System.out.println("Stack spans       : " + Arrays.toString(span));

        sc.close();
    }
}