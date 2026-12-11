// Problem: Leetcode 264. Ugly Number II (ugly-number-ii)
// https://leetcode.com/problems/ugly-number-ii
class Solution {
public:
    int nthUglyNumber(int n) {
        
        int uglyNumbers[1691];
        
        uglyNumbers[1] = 1;
        
        int i = 1, j = 1, k = 1, count = 1;
        
        while (count < 1690) {
            int ni = uglyNumbers[i] * 2;
            int nj = uglyNumbers[j] * 3;
            int nk = uglyNumbers[k] * 5;
            
            int curr = min({ni, nj, nk});
            uglyNumbers[++count] = curr;
            
            if (curr == ni) i++;
            if (curr == nj) j++;
            if (curr == nk) k++;
        }
        
        return uglyNumbers[n];
    }
};