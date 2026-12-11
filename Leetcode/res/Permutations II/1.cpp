// Problem: Leetcode 47. Permutations II (permutations-ii)
// https://leetcode.com/problems/permutations-ii
class Solution {
public:
    vector<vector<int>> permuteUnique(vector<int>& nums) {
        unordered_map<int, int> candidates;
        vector<vector<int>> res;
        vector<int> acc;
        
        for (int n : nums) {
            candidates[n]++;
        }
        
        solveAux(candidates, res, acc, nums.size());
        return res;
    }
    
    void solveAux(unordered_map<int, int>& candidates, vector<vector<int>>& res, vector<int>& acc, int limit){
        if (acc.size() == limit) {
            vector<int> acc_copy;
            for (int n : acc) acc_copy.push_back(n);
            
            res.push_back(acc_copy);
            return;
        }
        
        for (auto candidate : candidates) {
            if (candidate.second) {
                acc.push_back(candidate.first);
                candidates[candidate.first]--;
                solveAux(candidates, res, acc, limit);
                acc.pop_back();
                candidates[candidate.first]++;
            }
        }
    }
};