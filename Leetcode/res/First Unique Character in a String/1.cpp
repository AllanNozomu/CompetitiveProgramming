// Problem: Leetcode 387. First Unique Character in a String (first-unique-character-in-a-string)
// https://leetcode.com/problems/first-unique-character-in-a-string
class Solution {
public:
    int firstUniqChar(string s) {
        int memo[26] = {};
        for (auto c : s){
            memo[c - 'a']++;
        }
        for (int i = 0 ; i < s.size(); ++i){
            if (memo[s[i] - 'a'] == 1){
                return i;
            }
        }
        return -1;
    }
};