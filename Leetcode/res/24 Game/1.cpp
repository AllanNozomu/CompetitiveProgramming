// Problem: Leetcode 679. 24 Game (24-game)
// https://leetcode.com/problems/24-game
class Solution {
public:

    bool judgePoint24(vector<int>& nums) {
        vector<double> numsDouble;
        for (auto i : nums) {
            numsDouble.push_back(i);
        }
        return dfs(numsDouble);
    }
    
    bool dfs(vector<double>& nums) {
        if (nums.size() == 1) {
            if (abs(nums[0] - 24) <= 0.001) 
                return true;
            return false;
        }
        
        for (int i = 0 ; i < nums.size(); ++i) {
            for (int j = i + 1; j < nums.size(); ++j) {
                double nI = nums[i];
                double nJ = nums[j];
                
                nums.erase(nums.begin() + j);
                nums.erase(nums.begin() + i);
                
                nums.push_back(nI + nJ);
                if (dfs(nums)) 
                    return true;
                nums.pop_back();
                
                nums.push_back(nI * nJ);
                if (dfs(nums)) 
                    return true;
                nums.pop_back();
                
                nums.push_back(nI - nJ);
                if (dfs(nums)) 
                    return true;
                nums.pop_back();
                nums.push_back(nJ - nI);
                if (dfs(nums)) 
                    return true;
                nums.pop_back();
                
                if (nJ > 0) {
                    nums.push_back(nI / nJ);
                    if (dfs(nums)) 
                        return true;
                    nums.pop_back();
                }
                if (nI > 0) {
                    nums.push_back(nJ / nI);
                    if (dfs(nums)) 
                        return true;
                    nums.pop_back();
                }
                
                nums.insert(nums.begin() + i, nI);
                nums.insert(nums.begin() + j, nJ);
            }
        }
        return false;
        
    }
};