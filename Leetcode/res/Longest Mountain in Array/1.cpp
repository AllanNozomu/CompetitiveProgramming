// Problem: Leetcode 845. Longest Mountain in Array (longest-mountain-in-array)
// https://leetcode.com/problems/longest-mountain-in-array
class Solution {
public:
    int longestMountain(vector<int>& A) {
        if (A.size() < 2){
            return 0;
        }
        
        int start = -1;
        int status = 0;
        int previous = A[0];
        int res = 0;
        int i;
        
        for (i = 1; i < A.size(); ++i) {
            int now = A[i];
            
            if (status == 0) {
                if (previous < now) {
                    status = 1;
                    start = i - 1;
                }
            } else if (status == 1) {
                if (previous > now) {
                    status = -1;
                } else if (previous == now) {
                    status = 0;
                }
            } else if (status == -1) {
                if (previous == now) {
                    res = max(res, i - start);
                    status = 0;
                } else if (previous < now) {
                    res = max(res, i - start);
                    status = 1;
                    start = i - 1;
                }
            }
            
            previous = now;
        }
        if (status == -1) {
            res = max(res, i - start);
        }
        return res;
    }
};