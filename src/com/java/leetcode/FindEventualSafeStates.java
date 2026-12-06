package com.java.leetcode;

import java.util.*;

public class FindEventualSafeStates {

    public static List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> res = new ArrayList<>();
        int V = graph.length;
        Map<Integer, Boolean> terminalNode = new HashMap<>();
        for (int i = 0; i < V; ++i) {
            if (graph[i].length == 0) {
                terminalNode.put(i, true);
                res.add(i);
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        boolean[] vis = new boolean[V];
        for (int i = 0; i < V; ++i) {
            if (!vis[i]) {
                vis[i] = true;
                queue.offer(i);
                while (!queue.isEmpty()) {
                    int front = queue.poll();
                    for (int child:graph[front]) {
                        if (!vis[child]) {
                            vis[child] = true;
                            queue.offer(child);
                        }
                        if (terminalNode.containsKey(child)) {
                            res.add(front);
                        }
                    }
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] graph = new int[][]{{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}};
        eventualSafeNodes(graph).forEach(System.out::println);
    }
}
