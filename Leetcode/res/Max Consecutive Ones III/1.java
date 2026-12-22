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
                while (k == 0) {
                    if(nums[left] == 0) {
                        k++;
                    }
                    left++;
                    currentAmount--;
                }
                k--;
                currentAmount++;
                maxAmount = Math.max(maxAmount, currentAmount);
            }
        }

        return maxAmount;
    }
}