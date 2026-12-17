// Problem: Leetcode 69. Sqrtx (sqrtx)
// https://leetcode.com/problems/sqrtx
class Solution {
    public int mySqrt(int x) {

        long left = 0;
        long right = x;
        while(left < right) {
            long mid = (left + right + 1) / 2;
            long power = mid * mid;
            if (power == x) return (int)mid;
            if (power < x) {
                left = mid;
            }
            if (power > x) {
                right = mid - 1;
            }
        }
        return (int)left;
    }
}