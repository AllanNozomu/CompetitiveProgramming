// Problem: Leetcode 96. Unique Binary Search Trees (unique-binary-search-trees)
// https://leetcode.com/problems/unique-binary-search-trees
class Solution {
public:
    int numTrees(int n) {
        vector<int> dp = vector<int>(n + 1);
        dp[0] = 1;
        
        for (int i = 1; i <= n; ++i){
            for (int j = 0; j < i; ++j){
                dp[i] += dp[j] * dp[i - j - 1];
            }
        }
        return dp[n];
    }
};