// Problem: Leetcode 134. Gas Station (gas-station)
// https://leetcode.com/problems/gas-station
class Solution {
public:
    int canCompleteCircuit(vector<int>& gas, vector<int>& cost) {
        vector<int> diff = vector<int>(gas.size());
        for (int i = 0 ; i < gas.size(); ++i) {
            diff[i] = gas[i] - cost[i];
        }
        if (accumulate(diff.begin(), diff.end(), 0) < 0) return -1;
        
        int start = -1;
        int currSum = 0;
        for (int i = 0 ; i < diff.size(); ++i) {
            if (start < 0 && diff[i] >= 0) {
                start = i;
                currSum += diff[i];
            } else if (currSum + diff[i] < 0) {
                start = -1;
                currSum = 0;
            } else {
                currSum += diff[i];
            }
        }
        return start;
    }
};