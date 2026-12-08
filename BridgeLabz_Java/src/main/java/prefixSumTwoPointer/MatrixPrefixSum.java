package prefixSumTwoPointer;

import java.util.*;

/*
 * 2D Prefix Sum - Submatrix Sum Queries
 *
 * Given a matrix of R rows and C columns and Q queries, each query gives the
 * top-left cell (r1, c1) and the bottom-right cell (r2, c2) of a submatrix (0-based).
 * Build a 2D prefix sum array and answer each query in O(1) time.
 * If a query is invalid, display an error for that query.
 */
public class MatrixPrefixSum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt(), cols = sc.nextInt();
        int[][] m = new int[rows][cols];
        System.out.println("Enter the matrix:");
        for (int i = 0; i < rows; i++) for (int j = 0; j < cols; j++) m[i][j] = sc.nextInt();

        // p[i][j] = sum of the rectangle from (0,0) to (i-1, j-1)
        long[][] p = new long[rows + 1][cols + 1];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // add top and left, then subtract the overlap counted twice
                p[i + 1][j + 1] = m[i][j] + p[i][j + 1] + p[i + 1][j] - p[i][j];
            }
        }

        System.out.print("Enter number of queries: ");
        int q = sc.nextInt();
        for (int t = 1; t <= q; t++) {
            System.out.print("Query " + t + " (r1 c1 r2 c2): ");
            int r1 = sc.nextInt(), c1 = sc.nextInt(), r2 = sc.nextInt(), c2 = sc.nextInt();
            if (r1 < 0 || c1 < 0 || r2 >= rows || c2 >= cols || r1 > r2 || c1 > c2) {
                System.out.println("  Invalid query");
                continue;
            }
            long sum = p[r2 + 1][c2 + 1] - p[r1][c2 + 1] - p[r2 + 1][c1] + p[r1][c1];
            System.out.println("  Sum = " + sum);
        }

        sc.close();
    }
}