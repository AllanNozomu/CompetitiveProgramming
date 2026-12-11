// Problem: Leetcode 1283. Find the Smallest Divisor Given a Threshold (find-the-smallest-divisor-given-a-threshold)
// https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold
class Solution {
public:
    int getTreshold(vector<int>& nums, int divisor) {
        int sum = 0;
        for (int n : nums) {
            sum += n / divisor + (n % divisor > 0);
        }
        return sum;
    }
    
    int smallestDivisor(vector<int>& nums, int threshold) {
        int left = 1, right = 0;
        for (int n : nums) {
            right = max(right, n);
        }
        
        while(left < right) {
            int middle = (left + right) / 2;
            
            
            int res = getTreshold(nums, middle);
            if (res <= threshold) {
                right = middle;
            } else {
                left = middle + 1;   
            }
        }
        return left;
    }
};