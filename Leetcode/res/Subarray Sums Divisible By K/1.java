// Problem: Leetcode 974. Subarray Sums Divisible By K (subarray-sums-divisible-by-k)
// https://leetcode.com/problems/subarray-sums-divisible-by-k
class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int[] prefixSum = new int[nums.length + 1];
        int[] remainder = new int[k];
        prefixSum[0] = 0;
        remainder[0]++;
        for (int i = 0; i < nums.length; ++i) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
            remainder[((prefixSum[i + 1] % k) + k) % k]++;
        }

        int counter = 0;
        for (int i : remainder) {
            counter += i * (i - 1) / 2;;
        }
        return counter;
    }
}