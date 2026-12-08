package timeComplexity;

import java.util.*;

/*
 * HashMap vs LinkedHashMap vs TreeMap Performance
 *
 * Compare the performance of HashMap (O(1)), LinkedHashMap (O(1)) and
 * TreeMap (O(log N)) for different dataset sizes entered by the user.
 * For each size, measure the time taken to:
 *   1. Insert N key-value pairs
 *   2. Look up N keys
 *   3. Iterate over all entries
 * Also display the first 5 keys of each map to show how each map orders its keys.
 */
public class MapPerformanceComparison {

    static final int MAX_SIZE = 2_000_000;

    static String ms(long nanos) {
        return String.format("%.3f ms", nanos / 1_000_000.0);
    }

    // Run insert, lookup and iterate on one map and return the three times
    static String[] runTests(Map<Integer, Integer> map, int[] keys) {
        String[] t = new String[3];

        // 1. insert
        long s = System.nanoTime();
        for (int k : keys) map.put(k, k * 2);
        t[0] = ms(System.nanoTime() - s);

        // 2. lookup every key
        s = System.nanoTime();
        long sum = 0;
        for (int k : keys) sum += map.get(k);
        t[1] = ms(System.nanoTime() - s);

        // 3. iterate over all entries
        s = System.nanoTime();
        for (Map.Entry<Integer, Integer> e : map.entrySet()) sum += e.getValue();
        t[2] = ms(System.nanoTime() - s);

        if (sum == -1) System.out.println();   // uses sum so the loops aren't optimized away
        return t;
    }

    // Show the first 5 keys in the map's own order
    static String firstKeys(Map<Integer, Integer> map) {
        StringBuilder sb = new StringBuilder("[");
        int c = 0;
        for (int k : map.keySet()) {
            if (c++ == 5) break;
            sb.append(k).append(c < 5 ? ", " : "");
        }
        return sb.append(c > 5 ? ", ...]" : "]").toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of dataset sizes to test: ");
        int count = sc.nextInt();
        if (count <= 0) {
            System.out.println("Count must be positive.");
            sc.close();
            return;
        }

        int[] sizes = new int[count];
        for (int i = 0; i < count; i++) {
            System.out.print("Enter dataset size " + (i + 1) + ": ");
            sizes[i] = sc.nextInt();
            if (sizes[i] <= 0 || sizes[i] > MAX_SIZE) {
                System.out.println("Size must be between 1 and " + MAX_SIZE + ".");
                sc.close();
                return;
            }
        }

        Random rand = new Random(42);

        for (int n : sizes) {
            // keys 0..n-1 in shuffled order
            int[] keys = new int[n];
            for (int i = 0; i < n; i++) keys[i] = i;
            for (int i = n - 1; i > 0; i--) {
                int j = rand.nextInt(i + 1);
                int t = keys[i]; keys[i] = keys[j]; keys[j] = t;
            }

            Map<Integer, Integer> hash = new HashMap<>();
            Map<Integer, Integer> linked = new LinkedHashMap<>();
            Map<Integer, Integer> tree = new TreeMap<>();

            String[] h = runTests(hash, keys);
            String[] l = runTests(linked, keys);
            String[] t = runTests(tree, keys);

            System.out.println("\nDataset size N = " + n);
            System.out.printf("%-12s | %-14s | %-14s | %-14s%n", "Operation", "HashMap", "LinkedHashMap", "TreeMap");
            System.out.println("-----------------------------------------------------------------");
            System.out.printf("%-12s | %-14s | %-14s | %-14s%n", "Insert", h[0], l[0], t[0]);
            System.out.printf("%-12s | %-14s | %-14s | %-14s%n", "Lookup", h[1], l[1], t[1]);
            System.out.printf("%-12s | %-14s | %-14s | %-14s%n", "Iterate", h[2], l[2], t[2]);

            System.out.println("\nInserted order : " + Arrays.toString(Arrays.copyOf(keys, Math.min(5, n))));
            System.out.println("HashMap        : " + firstKeys(hash) + "  (no guaranteed order)");
            System.out.println("LinkedHashMap  : " + firstKeys(linked) + "  (insertion order)");
            System.out.println("TreeMap        : " + firstKeys(tree) + "  (sorted order)");
        }

        System.out.println("\nResult: HashMap is the fastest. LinkedHashMap keeps insertion order with a small cost.");
        System.out.println("TreeMap is slower (O(log N)) but keeps keys sorted.");

        sc.close();
    }
}