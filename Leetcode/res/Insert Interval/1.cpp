// Problem: Leetcode 57. Insert Interval (insert-interval)
// https://leetcode.com/problems/insert-interval
class Solution {
public:
    vector<vector<int>> insert(vector<vector<int>>& intervals, vector<int>& newInterval) {
        
        vector<vector<int>> result;
        int status = 0;
        // 0 - Not found
        // 1 - First found
        // 2 - Second found
        
        for (vector<int> currentInterval : intervals) {
            if (status == 2) {
                result.push_back(currentInterval);
            }
            
            if (status == 0)
                if (newInterval[0] > currentInterval[1]) {
                    result.push_back(currentInterval);
                } else {
                    newInterval[0] = min(newInterval[0], currentInterval[0]);
                    status = 1;
                }
            
            if (status == 1)
                if (currentInterval[0] <= newInterval[1]  && newInterval[1] <= currentInterval[1]) {
                    newInterval[1] = currentInterval[1];
                    result.push_back(newInterval);
                    status = 2;
                } else if (currentInterval[0] > newInterval[1]) {
                    result.push_back(newInterval);
                    result.push_back(currentInterval);
                    status = 2;
                }
            
            
            
        }
        if (status == 0 || status == 1){
            result.push_back(newInterval);
        }
        return result;
    }
};