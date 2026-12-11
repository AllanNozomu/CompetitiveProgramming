// Problem: Leetcode 1446. Consecutive Characters (consecutive-characters)
// https://leetcode.com/problems/consecutive-characters
class Solution {
public:
    int maxPower(string s) {
        int first = 1;
        char previous;
        int counter = 0;
        int res = 0;
        
        for (char c : s) {
            if (first) {
                first = 0;
                previous = c;
                counter = 1;
                continue;
            }
            if (c == previous) {
                counter++;
            } else {
                res = max(res, counter);
                counter = 1;
                previous = c;
            }
        }
        res = max(res, counter);
        return res;
    }
};