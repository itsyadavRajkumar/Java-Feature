//package com.java.leetcode;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Objects;
//
//public class SolveNQueens {
//    private boolean isSafe(List<List<String>> res, int x, int y, int n) {
//        for (int i = 0; i < n; ++i) {
//            if (Objects.equals(res.get(x).get(i), "Q")) return false;
//            if (Objects.equals(res.get(i).get(y), "Q")) return false;
//        }
//
////        diagonal
//        int i = x, j = y;
//        while (i >= 0 && j >= 0) {
//            if (Objects.equals(res.get(i).get(j), "Q")) return false;
//            i--;
//            --j;
//        }
//        i = x;
//        j = y;
//        while (i < n && j < n) {
//            if (Objects.equals(res.get(i).get(j), "Q")) return false;
//            i++;
//            j++;
//        }
//        i = x;
//        j = y;
//        while (i >= 0 && j < n) {
//            if (Objects.equals(res.get(i).get(j), "Q")) return false;
//            i--;
//            j++;
//        }
//        i = x;
//        j = y;
//        while (i < n && j >= 0) {
//            if (Objects.equals(res.get(i).get(j), "Q")) return false;
//            i++;
//            j--;
//        }
//        return true;
//    }
//
//    private void solve(List<List<String>> res, int x, int y, int n, int[][] directions) {
//        if (x < 0 || x > n || y < 0 || y > n) return;
//        res.get(x).set(y, "Q");
//        for (int[] dir : directions) {
//            if (isSafe(res, x, y, n)) {
//                int i = x + dir[0];
//                int j = y + dir[1];
//                solve(res, i, j, n, directions);
//            }
//        }
//        res.get(x).set(y, ".");
//    }
//
//    public static List<List<String>> solveNQueens(int n) {
//        List<List<String>> res = new ArrayList<>();
//        for (int i = 0; i < n; ++i) {
//            res.add(new ArrayList<>());
//            for (int j = 0; j < n; ++j) {
//                res.get(i).add(".");
//            }
//        }
//        int[][] directions = {
//                {1, 0},
//                {-1, 0},
//                {0, -1},
//                {0, 1}
//        };
//        solve(res, 0, 0, n, directions);
//        return res;
//    }
//
//    public static void main(String[] args) {
//        solveNQueens(4);
//    }
//}
