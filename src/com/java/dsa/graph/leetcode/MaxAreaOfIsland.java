package com.java.dsa.graph.leetcode;

public class MaxAreaOfIsland {
    private static void dfs(int[][] grid, int x, int y, int m, int n, int[][] directions, int[] res) {
        if (x < 0 || x >= m || y < 0 || y >= n) return;
        grid[x][y] = 0;
        for (int[] dir : directions) {
            int i = x + dir[0];
            int j = y + dir[1];
            if (i >= 0 && i < m && j >= 0 && j < n && grid[i][j] == 1) {
                res[0]++;
                dfs(grid, i, j, m, n, directions, res);
            }
        }
    }

    public static int maxAreaOfIsland(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int ans = Integer.MIN_VALUE;
        int[][] directions = {
                {1, 0},
                {0, 1},
                {0, -1},
                {-1, 0}
        };

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    int[] res = new int[1];
                    dfs(grid, i, j, m, n, directions, res);
                    ans = Math.max(res[0] + 1, ans);
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[][] grid = new int[][]{{0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0}, {0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0}, {0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0}};
        System.out.println(maxAreaOfIsland(grid));
    }
}
