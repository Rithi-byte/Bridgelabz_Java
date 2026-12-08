package prefixSumTwoPointer;

import java.util.*;

/*
 * Remove Duplicates from a Sorted Array In-Place
 *
 * Given a sorted array, using two pointers and without using extra arrays:
 *   1. Remove duplicates so that each value appears only once.
 *   2. Remove duplicates so that each value appears at most twice.
 * For each case, display the new length and the resulting elements.
 * If the input array is not sorted, display an error message.
 */
public class RemoveDuplicatesInPlace {

    // slow pointer k = where the next kept value goes, fast pointer i = current element
    static int keepAtMost(int[] a, int times) {
        int k = 0;
        for (int i = 0; i < a.length; i++) {
            // keep a[i] if fewer than 'times' values are kept, or it differs from the value 'times' places back
            if (k < times || a[i] != a[k - times]) a[k++] = a[i];
        }
        return k;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " sorted elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        for (int i = 1; i < n; i++) {
            if (a[i] < a[i - 1]) {
                System.out.println("Array is not sorted.");
                sc.close();
                return;
            }
        }

        int[] once = a.clone();
        int len1 = keepAtMost(once, 1);
        System.out.println("\nEach value once     : length " + len1 + " -> " + Arrays.toString(Arrays.copyOf(once, len1)));

        int[] twice = a.clone();
        int len2 = keepAtMost(twice, 2);
        System.out.println("Each value at most 2: length " + len2 + " -> " + Arrays.toString(Arrays.copyOf(twice, len2)));

        sc.close();
    }
}