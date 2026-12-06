package com.java.leetcode;

import java.util.Arrays;

public class Leetcode3727 {
    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        Integer[] arr = Arrays.stream(nums).boxed().toArray(Integer[]::new);
        Arrays.sort(arr, (o1, o2)-> Integer.compare(Math.abs(o1), Math.abs(o2)));
        int i = 0, j  = n - 1;
        long res = 0;
        while (i < j) {
            res += (long) arr[j] * arr[j] - (long) arr[i] * arr[i];
            i++;
            j--;
        }
        return res;
    }
}
