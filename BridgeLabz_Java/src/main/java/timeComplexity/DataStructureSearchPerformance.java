package timeComplexity;

import java.util.*;

/*
 * Comparing Different Data Structures for Searching
 *
 * Compare searching in an Array (O(N)), a HashSet (O(1)) and a TreeSet (O(log N))
 * for different dataset sizes entered by the user.
 *   1. Array: linear search
 *   2. HashSet: hashing
 *   3. TreeSet: balanced binary search tree
 * For each dataset size, perform the same set of searches on all three structures
 * and display the time taken and the number of elements found in a table.
 */
public class DataStructureSearchPerformance {

    static final int SEARCHES = 1000;        // number of lookups per structure
    static final int MAX_SIZE = 2_000_000;

    // Array: linear search
    static boolean arrayContains(int[] arr, int target) {
        for (int x : arr) if (x == target) return true;
        return false;
    }

    static String ms(long nanos) {
        return String.format("%.3f ms", nanos / 1_000_000.0);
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

        System.out.println("\nTime for " + SEARCHES + " searches:");
        System.out.printf("%-10s | %-16s | %-16s | %-16s | %s%n",
                "Size (N)", "Array (O(N))", "HashSet (O(1))", "TreeSet (O(logN))", "Found");
        System.out.println("-----------------------------------------------------------------------------");

        for (int n : sizes) {
            // data = even numbers 0, 2, 4, ... in shuffled order
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = i * 2;
            for (int i = n - 1; i > 0; i--) {              // Fisher-Yates shuffle
                int j = rand.nextInt(i + 1);
                int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
            }

            Set<Integer> hashSet = new HashSet<>();
            Set<Integer> treeSet = new TreeSet<>();
            for (int x : arr) {
                hashSet.add(x);
                treeSet.add(x);
            }

            // random targets: even ones are present, odd ones are not (about half found)
            int[] targets = new int[SEARCHES];
            for (int i = 0; i < SEARCHES; i++) targets[i] = rand.nextInt(2 * n);

            // Array search
            int found1 = 0;
            long s = System.nanoTime();
            for (int t : targets) if (arrayContains(arr, t)) found1++;
            long arrayTime = System.nanoTime() - s;

            // HashSet search
            int found2 = 0;
            s = System.nanoTime();
            for (int t : targets) if (hashSet.contains(t)) found2++;
            long hashTime = System.nanoTime() - s;

            // TreeSet search
            int found3 = 0;
            s = System.nanoTime();
            for (int t : targets) if (treeSet.contains(t)) found3++;
            long treeTime = System.nanoTime() - s;

            // all three should find the same number of targets
            String found = (found1 == found2 && found2 == found3) ? String.valueOf(found1) : "MISMATCH";

            System.out.printf("%-10d | %-16s | %-16s | %-16s | %s%n",
                    n, ms(arrayTime), ms(hashTime), ms(treeTime), found);
        }

        System.out.println("\nResult: HashSet is the fastest for lookups but uses extra memory.");
        System.out.println("TreeSet keeps elements sorted but is slightly slower than HashSet.");
        System.out.println("Array linear search is the slowest for large datasets.");

        sc.close();
    }
}