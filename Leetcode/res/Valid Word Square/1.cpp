// Problem: Leetcode 422. Valid Word Square (valid-word-square)
// https://leetcode.com/problems/valid-word-square
class Solution {
public:
    bool validWordSquare(vector<string>& words) {
        for (int i = 0; i < words.size(); ++i){
            for (int j = 0; j < words[i].size(); ++j){
                if (j >= words.size() || j >= words[i].size() || i >= words[j].size()) return false;
                if (words[i][j] != words[j][i]) return false;
            }
        }
        return true;
    }
};