// Problem: GeeksForGeeks: Smallest Subarray With Sum Greater Than X (smallest-subarray-with-sum-greater-than-x5651)
// https://www.geeksforgeeks.org/problems/smallest-subarray-with-sum-greater-than-x5651/1
class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        int minSize = arr.length + 1;
        int left = 0, right = 0;
        int currentSum = 0;

        // [1, 4, 45, 6, 0, 19]
        // 2
        // 4
        // 51
        // 3
        while(right < arr.length) {
            if (currentSum <= x) {
                currentSum += arr[right];
                right++;
            } else {
                minSize = Math.min(minSize, right - left);
                currentSum -= arr[left];
                left++;
            }
        }
        while(currentSum > x) {
            minSize = Math.min(minSize, right - left);
            currentSum -= arr[left];
            left++;
        }
        
        return minSize != arr.length + 1 ? minSize : 0;
    }
}