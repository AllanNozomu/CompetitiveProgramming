// Problem: Leetcode 643. Maximum Average Subarray I (maximum-average-subarray-i)
// https://leetcode.com/problems/maximum-average-subarray-i
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum = 0;
        int right;
        int left = 0;
        for (right = 0 ; right < k; ++right) {
            sum += nums[right];
        }

        double maxValue = sum;
        for (; right < nums.length; ++right, ++left) {
            sum += nums[right];
            sum -= nums[left];
            maxValue = Math.max(maxValue, sum);
        }
        return maxValue / k;
    }
}