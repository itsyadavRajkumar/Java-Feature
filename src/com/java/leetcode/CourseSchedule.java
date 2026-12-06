package com.java.leetcode;

import java.util.*;

public class CourseSchedule {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < numCourses; ++i) adj.put(i, new ArrayList<>());
        for (int[] node:prerequisites) {
            adj.get(node[0]).add(node[1]);
        }
        Queue<Integer> queue = new LinkedList<>();
        int[] inDegree = new int[numCourses];
        for (int i = 0; i < numCourses; ++i) {
            for (Integer node:adj.getOrDefault(i, new ArrayList<>())) {
                inDegree[node]++;
            }
        }
        for (int i = 0; i < numCourses; ++i) if (inDegree[i] == 0) queue.offer(i);
        int res = 0;
        while (!queue.isEmpty()) {
            int front = queue.poll();
            for (int node:adj.getOrDefault(front, new ArrayList<>())) {
                inDegree[node]--;
                if (inDegree[node] == 0) queue.offer(node);
            }
            res++;
        }
        return res == numCourses;
    }
}
