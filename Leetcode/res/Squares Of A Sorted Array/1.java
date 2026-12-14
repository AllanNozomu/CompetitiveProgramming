// Problem: Leetcode 977. Squares Of A Sorted Array (squares-of-a-sorted-array)
// https://leetcode.com/problems/squares-of-a-sorted-array
class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] response = new int[nums.length];
        for (int i = 0 ; i < nums.length; ++i) {
            nums[i] *= nums[i];
        }
        int left = 0;
        int right = nums.length - 1;
        for (int i = nums.length - 1; i >= 0; --i) {
            response[i] = Math.max(nums[left], nums[right]);
            if (nums[left] > nums[right]) {
                left++;
            } else {
                right--;
            }
        }
        return response;
    }
}