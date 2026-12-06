package com.java.leetcode;

public class SolveSudoku {
    private boolean isSafe(char[][] board, int x, int y, char val) {
//        row
        for (int i = 0; i < 9; ++i) if (board[i][y] == val) return false;
//        column
        for (int j = 0; j < 9; ++j) if (board[x][j] == val) return false;

        int row = x - x % 3;
        int col = y - y % 3;

        // Check 3x3 Subgrid
        for (int i = row; i < row + 3; ++i) {
            for (int j = col; j < col + 3; ++j) {
                if (board[i][j] == val) return false;
            }
        }

        return true;
    }

    private boolean solveSudoku(char[][] board, int x, int y) {
        if (x == 9) return true;
        if (y == 9) return solveSudoku(board, x + 1, 0);
        if (board[x][y] != '.') return solveSudoku(board, x, y + 1);
        for (char i = '1'; i <= '9'; ++i) {
            if (isSafe(board, x, y, i)) {
                board[x][y] = i;
                if (solveSudoku(board, x, y + 1)) return true;
                board[x][y] = '.';
            }
        }
        return false;
    }

    public void solveSudoku(char[][] board) {
        solveSudoku(board, 0, 0);
    }
}
