// Problem: Leetcode 560. Subarray Sum Equals K (subarray-sum-equals-k)
// https://leetcode.com/problems/subarray-sum-equals-k
import java.util.HashMap;

class Solution {
    public int subarraySum(int[] nums, int k) {
        int[] prefix = new int[nums.length];
        prefix[0] = nums[0];

        for (int i = 1 ; i < nums.length; ++i) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        int totalNumberOfSubarrays = 0;
        HashMap<Integer, Integer> subarrayCounter = new HashMap<>();

        subarrayCounter.put(0, 1);
        for (int i = 0; i < nums.length; ++i) {
            int subarrayToSearch = prefix[i] - k;
            totalNumberOfSubarrays += subarrayCounter.getOrDefault(subarrayToSearch, 0);
            subarrayCounter.computeIfAbsent(prefix[i], x -> 0);
            subarrayCounter.computeIfPresent(prefix[i], (key, v) -> v + 1);
        }

        return totalNumberOfSubarrays;
    }
}