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