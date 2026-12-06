package com.java.leetcode;

import java.util.LinkedList;
import java.util.Queue;

public class OrangesRotting {
    public static int orangesRotting(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int one = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) one++;
                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                    grid[i][j] = 0;
                }
            }
        }
        int cnt = 0;
        int[][] directions = {
                {1, 0},
                {-1, 0},
                {0, 1},
                {0, -1}
        };
        while (!queue.isEmpty()) {

            boolean flag = false;
            int len = queue.size();

            for (int i = 0; i < len; ++i) {
                int[] front = queue.poll();
                for (int[] dir : directions) {
                    int x = front[0] + dir[0];
                    int y = front[1] + dir[1];
                    if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                        one--;
                        grid[x][y] = 0;
                        queue.offer(new int[]{x, y});
                        flag = true;
                    }
                }
            }
            if (flag) cnt++;

        }

        return one == 0 ? cnt : -1;
    }

    public static void main(String[] args) {
        int[][] grid = {
                {2, 1, 1}, {1, 1, 0}, {0, 1, 1}
        };
        System.out.println(orangesRotting(grid));
    }
}
