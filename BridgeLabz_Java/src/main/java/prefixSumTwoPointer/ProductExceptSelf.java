package prefixSumTwoPointer;

import java.util.*;

/*
 * Product of Array Except Self
 *
 * Given an array of integers, build an output array where output[i] is the
 * product of all elements except a[i].
 *   1. Do not use division.
 *   2. Use prefix products (from the left) and suffix products (from the right).
 *   3. The solution must run in O(N) time and handle zeros correctly.
 */
public class ProductExceptSelf {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        long[] result = new long[n];

        // first pass: result[i] = product of everything to the LEFT of i
        long left = 1;
        for (int i = 0; i < n; i++) {
            result[i] = left;
            left *= a[i];
        }

        // second pass: multiply by the product of everything to the RIGHT of i
        long right = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= right;
            right *= a[i];
        }

        System.out.println("Input  : " + Arrays.toString(a));
        System.out.println("Output : " + Arrays.toString(result));

        sc.close();
    }
}