// Problem: Leetcode 42. Trapping Rain Water (trapping-rain-water)
// https://leetcode.com/problems/trapping-rain-water
class Solution {
public:
    int trap(vector<int>& height) {
        if (height.size() == 0) return 0;
        
        int length = height.size();

        vector<int> maxFromLeftRight = vector<int>(length, 0);
        vector<int> maxFromRightLeft = vector<int>(length, 0);
        
        maxFromLeftRight[0] = height[0];
        maxFromRightLeft[length - 1] = height[length - 1];
        
        for (int i = 1; i < length; ++i) {
            maxFromLeftRight[i] = max(height[i], maxFromLeftRight[i-1]);
            maxFromRightLeft[length - i - 1] = max(height[length - i - 1], maxFromRightLeft[length - i]);
        }
        
        int trappedWater = 0;
        for (int i = 0 ; i < length; ++i){
            trappedWater += min(maxFromLeftRight[i], maxFromRightLeft[i]) - height[i];
        }
        return trappedWater;
    }
};