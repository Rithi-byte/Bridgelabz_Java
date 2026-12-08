package treeAndGraph;

import java.util.*;

/*
 * Number of Islands in a Grid
 *
 * Given a grid of 0s (water) and 1s (land), an island is a group of 1s connected
 * horizontally or vertically (not diagonally).
 *   1. Count the number of islands.
 *   2. Display the size (number of cells) of each island.
 *   3. Display the size of the largest island.
 * The grid size and values are entered by the user.
 */
public class NumberOfIslands {

    static int rows, cols;

    // visit every land cell of this island and return how many there are
    static int dfs(int[][] grid, boolean[][] seen, int r, int c) {
        if (r < 0 || c < 0 || r >= rows || c >= cols) return 0;   // outside the grid
        if (grid[r][c] == 0 || seen[r][c]) return 0;              // water or already counted
        seen[r][c] = true;
        return 1 + dfs(grid, seen, r + 1, c) + dfs(grid, seen, r - 1, c)
                + dfs(grid, seen, r, c + 1) + dfs(grid, seen, r, c - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        rows = sc.nextInt();
        cols = sc.nextInt();
        int[][] grid = new int[rows][cols];
        System.out.println("Enter the grid (0 = water, 1 = land):");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) grid[r][c] = sc.nextInt();
        }

        boolean[][] seen = new boolean[rows][cols];
        List<Integer> sizes = new ArrayList<>();

        // every unseen land cell starts a new island
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1 && !seen[r][c]) sizes.add(dfs(grid, seen, r, c));
            }
        }

        System.out.println("\nNumber of islands : " + sizes.size());
        System.out.println("Island sizes      : " + sizes);
        System.out.println("Largest island    : " + (sizes.isEmpty() ? 0 : Collections.max(sizes)));

        sc.close();
    }
}