package javaStacksQueueHashmap.hashmap;

import java.util.*;

/*
 * Top K Frequent Elements
 *
 * Given an array of integers and a number K, return the K most frequent elements
 * along with how many times each one appears.
 * The solution must be better than O(n log n).
 * If K is greater than the number of distinct elements, display an error message.
 */
public class TopKFrequentElements {

    public static List<Integer> topK(int[] arr, int k, Map<Integer, Integer> freq) {
        // bucket sort: bucket[f] holds every number that appears exactly f times
        List<List<Integer>> bucket = new ArrayList<>();
        for (int i = 0; i <= arr.length; i++) bucket.add(new ArrayList<>());
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            bucket.get(e.getValue()).add(e.getKey());
        }

        // walk the buckets from the highest frequency down and stop once we have k numbers
        List<Integer> result = new ArrayList<>();
        for (int f = arr.length; f >= 1 && result.size() < k; f--) {
            for (int num : bucket.get(f)) {
                if (result.size() < k) result.add(num);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // count how many times each number appears
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : arr) freq.merge(x, 1, Integer::sum);

        System.out.print("Enter K: ");
        int k = sc.nextInt();
        if (k < 1 || k > freq.size()) {          // K must be within the number of distinct values
            System.out.println("Invalid K. It must be between 1 and " + freq.size() + ".");
            sc.close();
            return;
        }

        List<Integer> res = topK(arr, k, freq);

        System.out.println("\nFrequency map : " + freq);
        System.out.println("Top " + k + " frequent elements: " + res);
        for (int x : res) {
            System.out.println("  " + x + " -> " + freq.get(x) + " times");
        }

        sc.close();
    }
}