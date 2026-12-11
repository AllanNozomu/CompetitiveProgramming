// Problem: Leetcode 40. Combination Sum II (combination-sum-ii)
// https://leetcode.com/problems/combination-sum-ii
class Solution {
public:

    
    vector<vector<int>> combinationSum2(vector<int>& candidates, int target) {
        bitset<100> mask;
        
        vector<unsigned long int> masks;
        
        sort(candidates.begin(), candidates.end());
        
        combinationSumAux(candidates, mask, target, 0, 0, masks);
        return tranformBitset(masks, candidates);;
    }
    
    void combinationSumAux(vector<int>& candidates, bitset<100>& mask, int target, int current, int index, vector<unsigned long int>& res) {
        if (current == target) {
            res.push_back(mask.to_ulong());
        }
        
        if (index >= candidates.size()) return;
        
        if (current + candidates[index] > target) return;
        combinationSumAux(candidates, mask, target, current, index+1, res);
        
        mask[index] = 1;
        combinationSumAux(candidates, mask, target, current + candidates[index], index+1, res);
        mask[index] = 0;
    }
    
    vector<vector<int>> tranformBitset(vector<unsigned long int>& masks, vector<int>& candidates) {
        vector<vector<int>> res;
        
        unordered_set<string> appeared;
        
        for (auto& mask : masks) {
            string key = "";
            bitset<100> bmask (mask);
            vector<int> candidate;
            
            for (int i = 0 ; i < candidates.size(); ++i) {
                if (bmask[i]) {
                    candidate.push_back(candidates[i]);
                    key += "-" + to_string(candidates[i]);
                }
            }
            if (appeared.find(key) == appeared.end()) {
                res.push_back(candidate);
                appeared.insert(key);
            }
        }
        
        return res;
    }
};