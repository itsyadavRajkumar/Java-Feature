//package com.java.leetcode;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//public class MinimumHeightTrees {
//    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
//        Map<Integer, List<Integer>> adj = new HashMap<>();
//        for (int i  = 0; i < n; ++i) adj.put(i, new ArrayList<>());
//        for (int[] node : edges) {
//            adj.get(node[0]).add(node[1]);
//            adj.get(node[1]).add(node[0]);
//        }
//
//    }
//}
