package com.java.dsa.graph.leetcode;

import java.util.*;

public class IsBipartite {
    public static boolean isBipartite(int[][] graph) {
        int V = graph.length;
        Queue<Integer> queue = new LinkedList<>();
        int[] color = new int[V];
        for (int i = 0; i < V; ++i) {
            if (color[i] == 0) {
                queue.offer(i);
                color[i] = 1;
                while (!queue.isEmpty()) {
                    int parent = queue.poll();
                    for (int node : graph[parent]) {
                        if (color[node] == 0) {
                            color[node] = -1 * color[parent];
                            queue.offer(node);
                        } else if (parent != node && color[node] == color[parent]) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] graph = new int[][]{{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}};
        System.out.println(isBipartite(graph));
    }
}
