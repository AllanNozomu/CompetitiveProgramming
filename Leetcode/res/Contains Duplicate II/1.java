// Problem: Leetcode 219. Contains Duplicate II (contains-duplicate-ii)
// https://leetcode.com/problems/contains-duplicate-ii

import java.util.HashMap;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        // [1,2,3,1], k = 3
        // {1 : [0, 3], 2: [1], 3: [2]}
        // [1,2,3,1,2,3,1], k = 2
        // {1: [0, 3, 6], 2: [1, 4], 3: [2, 5]}
        HashMap<Integer, Integer> lastOccurence = new HashMap<>();

        for (int i = 0 ; i < nums.length; ++i) {
            if (lastOccurence.containsKey(nums[i])) {
                int j = lastOccurence.get(nums[i]);
                if (Math.abs(i - j) <= k) {
                    return true;
                }
            }
            lastOccurence.put(nums[i], i);
        }
        return false;
    }

    private boolean bruteForceSolution(int[] nums, int k) {
        for (int i = 0; i < nums.length; ++i) {
            for (int j = 0; j < nums.length; ++j) {
                if (i != j && nums[i] == nums[j] && Math.abs(i - j) <= k) {
                    return true;
                }
            }
        }
        return false;
    }
}