// Problem: Leetcode 35. Search Insert Position (search-insert-position)
// https://leetcode.com/problems/search-insert-position
class Solution {
public:
    int searchInsert(vector<int>& nums, int target) {
        int left = 0, right = nums.size() - 1;
        
        while(left <= right) {
            int mid = (left + right) / 2;
            
            if (nums[mid] == target) return mid;
            
            if (target < nums[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
};