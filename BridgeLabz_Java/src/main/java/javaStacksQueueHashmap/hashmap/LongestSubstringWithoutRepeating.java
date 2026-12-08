package javaStacksQueueHashmap.hashmap;

import java.util.*;

/*
 * Longest Substring Without Repeating Characters
 *
 * Given a string, find the length of the longest substring that contains no
 * repeating characters, and display that substring.
 */
public class LongestSubstringWithoutRepeating {

    // Returns {length, startIndex} of the longest substring with no repeats
    public static int[] longest(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>(); // character -> last index seen
        int left = 0;                // start of the current window
        int best = 0, bestStart = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // if c is already inside the window, move left just past its old position
            if (lastSeen.containsKey(c) && lastSeen.get(c) >= left) {
                left = lastSeen.get(c) + 1;
            }
            lastSeen.put(c, right);  // update the latest position of c

            if (right - left + 1 > best) {     // found a longer window
                best = right - left + 1;
                bestStart = left;
            }
        }
        return new int[]{best, bestStart};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        if (s.isEmpty()) {
            System.out.println("String is empty. Length = 0");
            sc.close();
            return;
        }

        int[] res = longest(s);

        System.out.println("\nLength    : " + res[0]);
        System.out.println("Substring : \"" + s.substring(res[1], res[1] + res[0]) + "\"");

        sc.close();
    }
}