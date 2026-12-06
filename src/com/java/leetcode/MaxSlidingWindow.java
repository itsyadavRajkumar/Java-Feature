package com.java.leetcode;

import java.util.Deque;
import java.util.LinkedList;

public class MaxSlidingWindow {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        int i = 0, j = 0;
        Deque<Integer> deque = new LinkedList<>();
        while (j < n) {
            while (!deque.isEmpty() && nums[deque.getLast()] < nums[j]) deque.removeLast();
            deque.addLast(j);
            if (j - i + 1 == k) {
                res[i] = nums[deque.getFirst()];
                if (i == deque.getFirst()) deque.removeFirst();
                i++;
            }
            j++;
        }
        return res;
    }
}
