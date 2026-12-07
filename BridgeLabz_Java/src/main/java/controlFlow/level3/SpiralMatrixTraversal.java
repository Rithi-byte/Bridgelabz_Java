package controlFlow.level3;
import java.util.ArrayList;
import java.util.List;

/*
 * Problem 1: Spiral Matrix Traversal
 *
 * Given an M x N matrix, return its elements in clockwise spiral order,
 * starting from the top-left corner. Then build an N x N matrix filled with
 * the numbers 1 to N*N in the same spiral order.
 *  - Track four boundaries (top row, bottom row, left column, right column)
 *    and shrink them after each pass.
 *  - Must work for square and non-square matrices, a single row and a single column.
 *
 * Example: [[1,2,3],[4,5,6],[7,8,9]] -> 1 2 3 6 9 8 7 4 5
 */
public class SpiralMatrixTraversal {

    // Returns the elements of the matrix in clockwise spiral order
    static List<Integer> getSpiralOrder(int[][] matrix) {
        List<Integer> spiralElements = new ArrayList<>();
        if (matrix.length == 0) {
            return spiralElements;
        }

        int topRow = 0;
        int bottomRow = matrix.length - 1;
        int leftColumn = 0;
        int rightColumn = matrix[0].length - 1;

        // Keep going while there is at least one unvisited row and column
        while (topRow <= bottomRow && leftColumn <= rightColumn) {
            // Left to right along the top row
            for (int column = leftColumn; column <= rightColumn; column++) {
                spiralElements.add(matrix[topRow][column]);
            }
            topRow++;

            // Top to bottom along the right column
            for (int row = topRow; row <= bottomRow; row++) {
                spiralElements.add(matrix[row][rightColumn]);
            }
            rightColumn--;

            // Right to left along the bottom row, only if a row is still left
            if (topRow <= bottomRow) {
                for (int column = rightColumn; column >= leftColumn; column--) {
                    spiralElements.add(matrix[bottomRow][column]);
                }
                bottomRow--;
            }

            // Bottom to top along the left column, only if a column is still left
            if (leftColumn <= rightColumn) {
                for (int row = bottomRow; row >= topRow; row--) {
                    spiralElements.add(matrix[row][leftColumn]);
                }
                leftColumn++;
            }
        }
        return spiralElements;
    }

    // Builds an N x N matrix filled with 1 to N*N in spiral order
    static int[][] generateSpiralMatrix(int matrixSize) {
        int[][] spiralMatrix = new int[matrixSize][matrixSize];
        int nextValue = 1;
        int topRow = 0;
        int bottomRow = matrixSize - 1;
        int leftColumn = 0;
        int rightColumn = matrixSize - 1;

        while (topRow <= bottomRow && leftColumn <= rightColumn) {
            for (int column = leftColumn; column <= rightColumn; column++) {
                spiralMatrix[topRow][column] = nextValue++;
            }
            topRow++;

            for (int row = topRow; row <= bottomRow; row++) {
                spiralMatrix[row][rightColumn] = nextValue++;
            }
            rightColumn--;

            if (topRow <= bottomRow) {
                for (int column = rightColumn; column >= leftColumn; column--) {
                    spiralMatrix[bottomRow][column] = nextValue++;
                }
                bottomRow--;
            }

            if (leftColumn <= rightColumn) {
                for (int row = bottomRow; row >= topRow; row--) {
                    spiralMatrix[row][leftColumn] = nextValue++;
                }
                leftColumn++;
            }
        }
        return spiralMatrix;
    }

    // Prints a matrix with aligned columns
    static void printMatrix(int[][] matrix) {
        for (int[] matrixRow : matrix) {
            for (int cellValue : matrixRow) {
                System.out.printf("%4d", cellValue);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] squareMatrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] wideMatrix = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        int[][] singleRowMatrix = {{1, 2, 3, 4, 5}};
        int[][] singleColumnMatrix = {{1}, {2}, {3}};

        System.out.println("3 x 3:         " + getSpiralOrder(squareMatrix));
        System.out.println("3 x 4:         " + getSpiralOrder(wideMatrix));
        System.out.println("Single row:    " + getSpiralOrder(singleRowMatrix));
        System.out.println("Single column: " + getSpiralOrder(singleColumnMatrix));

        System.out.println("\nGenerated 4 x 4 spiral matrix:");
        printMatrix(generateSpiralMatrix(4));
    }
}