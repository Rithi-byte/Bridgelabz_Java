package heapsAndPriorityQueue;

import java.util.*;

/*
 * Merge K Sorted Arrays
 *
 * Given K sorted arrays (each of any size), merge them into a single sorted array
 * using a PriorityQueue (Min Heap).
 * Each array should be entered by the user. If any array is not sorted,
 * display an error message.
 */
public class MergeKSortedArrays {

    static List<Integer> merge(int[][] arrays) {
        // each heap entry is {value, array index, element index}, ordered by value
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        // add the first element of every array
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i].length > 0) pq.offer(new int[]{arrays[i][0], i, 0});
        }

        List<Integer> result = new ArrayList<>();
        while (!pq.isEmpty()) {
            int[] top = pq.poll();                     // smallest value left overall
            result.add(top[0]);
            int arr = top[1], idx = top[2] + 1;
            if (idx < arrays[arr].length) {            // add the next element from the same array
                pq.offer(new int[]{arrays[arr][idx], arr, idx});
            }
        }
        return result;
    }

    // Check that an array is in ascending order
    static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i] < a[i - 1]) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of arrays (K): ");
        int k = sc.nextInt();
        if (k <= 0) {
            System.out.println("K must be positive.");
            sc.close();
            return;
        }

        int[][] arrays = new int[k][];
        for (int i = 0; i < k; i++) {
            System.out.print("Size of array " + (i + 1) + ": ");
            int size = sc.nextInt();
            arrays[i] = new int[size];
            System.out.print("Enter " + size + " sorted elements: ");
            for (int j = 0; j < size; j++) arrays[i][j] = sc.nextInt();

            if (!isSorted(arrays[i])) {
                System.out.println("Array " + (i + 1) + " is not sorted!");
                sc.close();
                return;
            }
        }

        System.out.println("\nMerged sorted array: " + merge(arrays));

        sc.close();
    }
}