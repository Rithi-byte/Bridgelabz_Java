package javaStacksQueueHashmap.hashmap;

import java.util.*;

/*
 * Group Anagrams
 *
 * Given an array of strings, group all the strings that are anagrams of each other.
 * Two strings are anagrams if they contain the same characters with the same frequency
 * in any order.
 * Display each group and the total number of groups.
 */
public class GroupAnagrams {

    static List<List<String>> group(String[] words) {
        // key = sorted letters of the word, value = all words with those letters
        Map<String, List<String>> map = new LinkedHashMap<>(); // keeps insertion order

        for (String w : words) {
            char[] chars = w.toCharArray();
            Arrays.sort(chars);                 // "tea" -> "aet"
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(w); // create the list if missing, then add
        }
        return new ArrayList<>(map.values());
    }

    static void solve(String[] words) {
        System.out.println("Input: " + Arrays.toString(words));
        List<List<String>> groups = group(words);
        for (List<String> g : groups) System.out.println("  " + g);
        System.out.println("  Total groups: " + groups.size() + "\n");
    }

    public static void main(String[] args) {
        solve(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"});
        solve(new String[]{"listen", "silent", "enlist", "google", "gooegl"});
    }
}