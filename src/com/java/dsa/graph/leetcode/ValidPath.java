package com.java.dsa.graph.leetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ValidPath {
    private static boolean validPath(Map<Integer, List<Integer>> adj, boolean[] vis, int src, int des) {
        vis[src] = true;
//        System.out.println(src);
        for (int node:adj.getOrDefault(src, new ArrayList<>())) {
            if (node == des) return true;
            if (!vis[node]) {
                if (validPath(adj, vis, node, des)) return true;
            }
        }
        return false;
    }
    public static boolean validPath(int n, int[][] edges, int source, int destination) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int[] edge:edges) {
            int u = edge[0];
            int v = edge[1];
            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            adj.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        }
        boolean[] vis = new boolean[n];
        return validPath(adj, vis, source, destination);
    }

    public static void main(String[] args) {
        int n = 10;
        int[][] edges = {
                {4,3},{1,4},{4,8},{1,7},{6,4},{4,2},{7,4},{4,0},{0,9},{5,4}
        };
        int src = 5;
        int des = 9;
        System.out.println(validPath(n, edges, src, des));
    }
}
