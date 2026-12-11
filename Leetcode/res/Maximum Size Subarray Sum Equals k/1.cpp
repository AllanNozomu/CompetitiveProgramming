// Problem: Leetcode 325. Maximum Size Subarray Sum Equals k (maximum-size-subarray-sum-equals-k)
// https://leetcode.com/problems/maximum-size-subarray-sum-equals-k
class Solution {
public:
    int maxSubArrayLen(vector<int>& nums, int k) {
        if (nums.size() == 0) return 0;
        
        vector<int> acc(nums.size() + 1, 0);
    
        for (int i = 1; i <= nums.size(); ++i){
            acc[i] = acc[i-1] + nums[i - 1];
        }
        
        int max_length = 0;
        for (int i = 0; i <= nums.size(); ++i){
            for (int j = i + 1; j <= nums.size(); ++j){
                if (acc[j] - acc[i] == k){
                    max_length = max(max_length, j - i);
                }
            }
        }
        return max_length;
    }
};