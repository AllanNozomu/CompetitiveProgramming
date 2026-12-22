// Problem: Leetcode 1004. Max Consecutive Ones III (max-consecutive-ones-iii)
// https://leetcode.com/problems/max-consecutive-ones-iii
class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0, right = 0;
        int maxAmount = 0;
        int currentAmount = 0;

        for (; right < nums.length; ++right) {
            if (nums[right] == 1) {
                currentAmount++;
                maxAmount = Math.max(maxAmount, currentAmount);
            } else {
                if (k == 0) {
                    while(nums[left] == 1) {
                        left++;
                        currentAmount--;
                    }
                    left++;
                    currentAmount--;
                    k++;
                }
                k--;
                currentAmount++;
                maxAmount = Math.max(maxAmount, currentAmount);
            }
        }

        return maxAmount;
    }
}