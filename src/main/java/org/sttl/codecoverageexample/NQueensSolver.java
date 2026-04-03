package org.sttl.codecoverageexample;

public class NQueensSolver {

    /**
     * Calculates the number of valid ways to place N queens on an NxN board.
     * @param n the size of the board and number of queens
     * @return the total number of distinct solutions
     */
    public int solveNQueens(int n) {
        // Edge Case 1: Invalid board size
        if (n < 0) {
            throw new IllegalArgumentException("Board size cannot be negative");
        }

        // Edge Case 2: Boards that mathematically have no solutions
        if (n == 2 || n == 3) {
            return 0;
        }

        // The board array stores the column index of the queen for each row.
        // board[row] = col
        int[] board = new int[n];
        return placeQueens(board, 0, n);
    }

    private int placeQueens(int[] board, int row, int n) {
        // Base case: If we successfully reached the end, we found 1 valid solution
        if (row == n) {
            return 1;
        }

        int count = 0;
        // Try placing a queen in every column of the current row
        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col)) {
                board[row] = col; // Place the queen
                count += placeQueens(board, row + 1, n); // Move to the next row
            }
        }
        return count;
    }

    private boolean isSafe(int[] board, int row, int col) {
        for (int i = 0; i < row; i++) {
            // Check if there is another queen in the same column
            // or on the same diagonal
            if (board[i] == col || Math.abs(board[i] - col) == Math.abs(i - row)) {
                return false;
            }
        }
        return true;
    }
}