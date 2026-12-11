// Problem: Leetcode 1217. Minimum Cost to Move Chips to The Same Position (minimum-cost-to-move-chips-to-the-same-position)
// https://leetcode.com/problems/minimum-cost-to-move-chips-to-the-same-position
class Solution {
public:
    int minCostToMoveChips(vector<int>& position) {
        long long odd = 0, even = 0;
        for (long long p : position) {
            if (p % 2) {
                odd++;
            } else{
                even++;
            }
        }
        return min(odd, even);
    }
};