package com.java.gfg;

import java.util.*;

public class Dijkstra {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src) {
        // code here
        PriorityQueue<int[]> priorityQueue =
                new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int V = adj.size();
        ArrayList<Integer> res = new ArrayList<>();
        for (int i = 0; i < V; ++i)
            res.add(Integer.MAX_VALUE);
        priorityQueue.offer(new int[]{0, src});
        res.set(src, 0);
        while (!priorityQueue.isEmpty()) {
            int[] front = priorityQueue.poll();
            if (front[0] > res.get(front[1])) continue;
            for (ArrayList<Integer> node : adj.get(front[1])) {
                int child = node.getFirst();
                int wt = node.getLast();
                if (wt + front[0] < res.get(child)) {
                    res.set(child, wt + front[0]);
                    priorityQueue.offer(new int[]{wt + front[0], child});
                }
            }
        }
        return res;
    }
}
