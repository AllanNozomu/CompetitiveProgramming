// Problem: Leetcode 525. Contiguous Array (contiguous-array)
// https://leetcode.com/problems/contiguous-array

class Solution {
    public int findMaxLength(int[] nums) {
        int[] prefix = new int[nums.length + 1];
        int[] appearencePositive = new int[nums.length + 1];
        int[] appearenceNegative = new int[nums.length + 1];
        appearencePositive[0] = 0;
        int maxLength = 0;

        for (int i = 0; i < nums.length; ++i) {
            int current = prefix[i] + (nums[i] == 0 ? -1 : 1);
            prefix[i + 1] = current;
            int[] appearence;

            if (current >= 0) {
                appearence = appearencePositive;
            } else {
                appearence = appearenceNegative;
                current = -current;
            }
            if (appearence[current] > 0 || current == 0) {
                maxLength = Math.max(i - appearence[current] + 1, maxLength);
            } else {
                appearence[current] = i + 1;
            }
        }

        return maxLength;
    }
}