// Problem: Leetcode 583. Delete Operation for Two Strings (delete-operation-for-two-strings)
// https://leetcode.com/problems/delete-operation-for-two-strings
class Solution {
public:
    int minDistance(string word1, string word2) {
        if (word1 == "" || word2 == ""){
            return max(word1.size(), word2.size());
        } 
        vector<vector<int>> dp(word1.size() + 1, vector<int>(word2.size() + 1, 0));
        
        for (int i = 1 ; i <= word1.size(); ++i){
            for (int j = 1; j <= word2.size(); ++j){
                if (word1[i-1] == word2[j-1]) {
                    dp[i][j] = dp[i-1][j-1] + 1;
                } else {
                    dp[i][j] = max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        
        return word1.size() + word2.size() - 2 * dp[word1.size()][word2.size()];
    }
};
