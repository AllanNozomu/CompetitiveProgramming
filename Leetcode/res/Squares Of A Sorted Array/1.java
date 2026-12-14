// Problem: Leetcode 977. Squares Of A Sorted Array (squares-of-a-sorted-array)
// https://leetcode.com/problems/squares-of-a-sorted-array
class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] counter = new int[10001];
        int biggest = nums[0];
        for (int num : nums) {
            int abs = Math.abs(num);
            counter[abs]++;
            biggest = Math.max(biggest, abs);
        }
        int[] squares = new int[nums.length];
        int total = 0;
        for (int i = 0; i <= biggest; ++i) {
            int qty = counter[i];
            for (int j = 0; j < qty; ++j) {
                squares[total] = i * i;
                total++;
            }
        }
        return squares;
    }
}