package com.java.gfg;

import java.util.*;

public class TopoSort {
    private static ArrayList<Integer> kahnsAlgorithm(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> res = new ArrayList<>();
        int V = adj.size();
        int[] degree = new int[V];
        for (int i = 0; i < V; ++i)
            for (int j = 0; j < adj.get(i).size(); ++j) degree[adj.get(i).get(j)]++;
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < V; ++i) if (degree[i] == 0) queue.offer(i);
        while (!queue.isEmpty()) {
            int front = queue.poll();
            res.add(front);
            for (int node : adj.get(front)) {
                degree[node]--;
                if (degree[node] == 0) queue.offer(node);
            }
        }
        return res;
    }

    private void topoSortDFS(ArrayList<ArrayList<Integer>> adj, boolean[] vis, ArrayList<Integer> res, int parent) {
        vis[parent] = true;
        for (Integer node : adj.get(parent)) {
            if (!vis[node]) {
                topoSortDFS(adj, vis, res, node);
            }
        }
        res.add(parent);
    }

    private ArrayList<Integer> topoSortDFS(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> res = new ArrayList<>();
        int V = adj.size();
        boolean[] vis = new boolean[V];
        for (int i = 0; i < V; ++i)
            if (!vis[i])
                topoSortDFS(adj, vis, res, i);
        Collections.reverse(res);
        return res;
    }

    private static ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        return kahnsAlgorithm(adj);
//        return topoSortDFS(adj);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int V = scanner.nextInt();
        int e = scanner.nextInt();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; ++i) adj.add(new ArrayList<>());
        for (int i = 0; i < e; ++i) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            adj.get(u).add(v);
        }
        ArrayList<Integer> res = topoSort(adj);
        for (int node : res) System.out.print(node + " ");
    }
}
