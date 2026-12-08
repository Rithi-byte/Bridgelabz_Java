package heapsAndPriorityQueue;

import java.util.*;

/*
 * Top K Frequent Words
 *
 * Given a sentence and a number K, find the K most frequent words using a
 * PriorityQueue.
 *   1. Words are case-insensitive and punctuation should be ignored.
 *   2. Words with higher frequency come first.
 *   3. If two words have the same frequency, the alphabetically smaller word comes first.
 * Display each word with its frequency.
 */
public class TopKFrequentWords {

    static List<Map.Entry<String, Integer>> topK(Map<String, Integer> freq, int k) {
        // min heap: lowest frequency on top; on ties, the alphabetically larger word is on top
        PriorityQueue<Map.Entry<String, Integer>> pq = new PriorityQueue<>(
                (a, b) -> !a.getValue().equals(b.getValue())
                        ? a.getValue() - b.getValue()
                        : b.getKey().compareTo(a.getKey()));

        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            pq.offer(e);
            if (pq.size() > k) pq.poll();              // remove the weakest candidate
        }

        // the heap gives the weakest first, so reverse to get the best first
        List<Map.Entry<String, Integer>> result = new ArrayList<>();
        while (!pq.isEmpty()) result.add(pq.poll());
        Collections.reverse(result);
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine().toLowerCase().trim();
        if (text.isEmpty()) {
            System.out.println("Sentence is empty.");
            sc.close();
            return;
        }

        // count the words (split on anything that is not a letter or digit)
        Map<String, Integer> freq = new HashMap<>();
        for (String w : text.split("\\W+")) {
            if (!w.isEmpty()) freq.merge(w, 1, Integer::sum);
        }

        System.out.print("Enter K: ");
        int k = sc.nextInt();
        if (k < 1 || k > freq.size()) {
            System.out.println("Invalid K. It must be between 1 and " + freq.size() + ".");
            sc.close();
            return;
        }

        System.out.println("\nTop " + k + " frequent words:");
        for (Map.Entry<String, Integer> e : topK(freq, k)) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue());
        }

        sc.close();
    }
}