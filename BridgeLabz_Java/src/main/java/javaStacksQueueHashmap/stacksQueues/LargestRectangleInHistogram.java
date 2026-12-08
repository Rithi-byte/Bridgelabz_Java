package javaStacksQueueHashmap.stacksQueues;

import java.util.*;

/*
 * Largest Rectangle in Histogram
 *
 * Given an array of bar heights in a histogram where every bar has width 1,
 * find the area of the largest rectangle that can be formed within the histogram.
 * Solve it using:
 *   1. Brute Force approach
 *   2. Stack approach in O(n) time
 */
public class LargestRectangleInHistogram {

    // 1. Brute force: try every pair (start, end) and track the smallest bar between them
    static int bruteForce(int[] h) {
        int max = 0;
        for (int i = 0; i < h.length; i++) {
            int minH = Integer.MAX_VALUE;
            for (int j = i; j < h.length; j++) {
                minH = Math.min(minH, h[j]);          // the rectangle height is limited by the shortest bar
                max = Math.max(max, minH * (j - i + 1));
            }
        }
        return max;
    }

    // 2. Stack: keep the indices of bars in increasing height order
    static int usingStack(int[] h) {
        Deque<Integer> stack = new ArrayDeque<>();
        int max = 0;
        for (int i = 0; i <= h.length; i++) {
            int cur = (i == h.length) ? 0 : h[i];     // a height-0 bar at the end clears the stack

            // a shorter bar arrived, so finish the rectangles of the taller bars before it
            while (!stack.isEmpty() && cur < h[stack.peek()]) {
                int height = h[stack.pop()];
                // width runs from just after the new stack top up to just before i
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                max = Math.max(max, height * width);
            }
            stack.push(i);
        }
        return max;
    }

    static void solve(int[] h) {
        System.out.println("Heights: " + Arrays.toString(h));
        System.out.println("  Brute force : " + bruteForce(h));
        System.out.println("  Stack       : " + usingStack(h) + "\n");
    }

    public static void main(String[] args) {
        solve(new int[]{2, 1, 5, 6, 2, 3});
        solve(new int[]{6, 2, 5, 4, 5, 1, 6});
    }
}