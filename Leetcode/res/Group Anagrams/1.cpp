// Problem: Leetcode 49. Group Anagrams (group-anagrams)
// https://leetcode.com/problems/group-anagrams
class Solution {
public:
    string countSort(string& s) {
        int alphabet[26] = {};
        
        for (auto c : s){
            alphabet[c - 'a']++;
        }
        string sorted;
        for (int i = 0; i < 26; ++i) {
            for (int j = 0 ; j < alphabet[i]; j++) {
                sorted += (i + 'a');
            }
        }
        return sorted;
    }
    
    vector<vector<string>> groupAnagrams(vector<string>& strs) {
        unordered_map<string, vector<string>> groupedAnagrams;
        
        for (auto current : strs) {
            groupedAnagrams[countSort(current)].push_back(current);
        }
        
        vector<vector<string>> res;
        for (pair<string, vector<string>> groupedAnagram : groupedAnagrams) {
            res.push_back(groupedAnagram.second);
        }
        
        return res;
    }
};