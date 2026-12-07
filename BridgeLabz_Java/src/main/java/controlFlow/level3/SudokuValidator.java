package controlFlow.level3;
/*
 * Problem 2: Sudoku Board Validator
 *
 * A 9 x 9 Sudoku board is stored as a 2D array where 0 means an empty cell.
 * Write a program that:
 *  - Checks every row, every column and every 3 x 3 box for duplicate digits
 *    (empty cells are skipped) and reports the FIRST conflict found.
 *  - Rejects any value outside 0 to 9.
 *  - Finds the first empty cell using a labeled break that exits both loops at once.
 *  - Prints one of: "Solved", "Valid but incomplete (first empty cell at ...)",
 *    or "Invalid: <reason>".
 */
public class SudokuValidator {

    private static final int BOARD_SIZE = 9;
    private static final int BOX_SIZE = 3;

    // Returns a description of the first rule violation, or null if the board is valid
    static String findFirstConflict(int[][] sudokuBoard) {
        // Check every row
        for (int row = 0; row < BOARD_SIZE; row++) {
            boolean[] seenInRow = new boolean[BOARD_SIZE + 1];
            for (int column = 0; column < BOARD_SIZE; column++) {
                int cellValue = sudokuBoard[row][column];
                if (cellValue < 0 || cellValue > BOARD_SIZE) {
                    return "Value " + cellValue + " out of range at row " + (row + 1) + ", column " + (column + 1);
                }
                // Empty cells cannot conflict with anything
                if (cellValue == 0) {
                    continue;
                }
                if (seenInRow[cellValue]) {
                    return "Duplicate " + cellValue + " in row " + (row + 1);
                }
                seenInRow[cellValue] = true;
            }
        }

        // Check every column
        for (int column = 0; column < BOARD_SIZE; column++) {
            boolean[] seenInColumn = new boolean[BOARD_SIZE + 1];
            for (int row = 0; row < BOARD_SIZE; row++) {
                int cellValue = sudokuBoard[row][column];
                if (cellValue == 0) {
                    continue;
                }
                if (seenInColumn[cellValue]) {
                    return "Duplicate " + cellValue + " in column " + (column + 1);
                }
                seenInColumn[cellValue] = true;
            }
        }

        // Check every 3 x 3 box, moving box by box
        for (int boxStartRow = 0; boxStartRow < BOARD_SIZE; boxStartRow += BOX_SIZE) {
            for (int boxStartColumn = 0; boxStartColumn < BOARD_SIZE; boxStartColumn += BOX_SIZE) {
                boolean[] seenInBox = new boolean[BOARD_SIZE + 1];
                for (int rowOffset = 0; rowOffset < BOX_SIZE; rowOffset++) {
                    for (int columnOffset = 0; columnOffset < BOX_SIZE; columnOffset++) {
                        int cellValue = sudokuBoard[boxStartRow + rowOffset][boxStartColumn + columnOffset];
                        if (cellValue == 0) {
                            continue;
                        }
                        if (seenInBox[cellValue]) {
                            int boxNumber = (boxStartRow / BOX_SIZE) * BOX_SIZE + (boxStartColumn / BOX_SIZE) + 1;
                            return "Duplicate " + cellValue + " in box " + boxNumber;
                        }
                        seenInBox[cellValue] = true;
                    }
                }
            }
        }
        return null;
    }

    // Validates the board and prints the result
    static void validateBoard(String boardName, int[][] sudokuBoard) {
        String firstConflict = findFirstConflict(sudokuBoard);
        if (firstConflict != null) {
            System.out.println(boardName + ": Invalid: " + firstConflict);
            return;
        }

        int emptyRow = -1;
        int emptyColumn = -1;

        // The labeled break leaves BOTH loops as soon as an empty cell is found
        searchLoop:
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int column = 0; column < BOARD_SIZE; column++) {
                if (sudokuBoard[row][column] == 0) {
                    emptyRow = row;
                    emptyColumn = column;
                    break searchLoop;
                }
            }
        }

        if (emptyRow == -1) {
            System.out.println(boardName + ": Solved");
        } else {
            System.out.println(boardName + ": Valid but incomplete (first empty cell at row "
                    + (emptyRow + 1) + ", column " + (emptyColumn + 1) + ")");
        }
    }

    // Makes an independent copy so test boards do not affect each other
    static int[][] copyBoard(int[][] originalBoard) {
        int[][] boardCopy = new int[BOARD_SIZE][];
        for (int row = 0; row < BOARD_SIZE; row++) {
            boardCopy[row] = originalBoard[row].clone();
        }
        return boardCopy;
    }

    public static void main(String[] args) {
        int[][] solvedBoard = {
                {5, 3, 4, 6, 7, 8, 9, 1, 2},
                {6, 7, 2, 1, 9, 5, 3, 4, 8},
                {1, 9, 8, 3, 4, 2, 5, 6, 7},
                {8, 5, 9, 7, 6, 1, 4, 2, 3},
                {4, 2, 6, 8, 5, 3, 7, 9, 1},
                {7, 1, 3, 9, 2, 4, 8, 5, 6},
                {9, 6, 1, 5, 3, 7, 2, 8, 4},
                {2, 8, 7, 4, 1, 9, 6, 3, 5},
                {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };

        // Remove two values to make an incomplete but valid board
        int[][] incompleteBoard = copyBoard(solvedBoard);
        incompleteBoard[2][4] = 0;
        incompleteBoard[6][1] = 0;

        // Put a second 5 in the first row
        int[][] duplicateBoard = copyBoard(solvedBoard);
        duplicateBoard[0][1] = 5;

        // Put an impossible value on the board
        int[][] outOfRangeBoard = copyBoard(solvedBoard);
        outOfRangeBoard[4][4] = 12;

        validateBoard("Solved board", solvedBoard);
        validateBoard("Incomplete board", incompleteBoard);
        validateBoard("Duplicate board", duplicateBoard);
        validateBoard("Out-of-range board", outOfRangeBoard);
    }
}