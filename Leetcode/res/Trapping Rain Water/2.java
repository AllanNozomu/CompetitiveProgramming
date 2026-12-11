// Problem: Leetcode 42. Trapping Rain Water (trapping-rain-water)
// https://leetcode.com/problems/trapping-rain-water
class Solution {
    public int trap(int[] height) {
        int nCells = height.length;
        int[] leftBiggest = new int[nCells];
        int[] rightBiggest = new int[nCells];

        leftBiggest[0] = height[0];
        rightBiggest[nCells - 1] = height[nCells - 1];
        
        for (int i = 1; i < nCells; ++i) {
            int rightIndex = nCells - i - 1;
            leftBiggest[i] = Math.max(leftBiggest[i-1], height[i]);
            rightBiggest[rightIndex] = Math.max(rightBiggest[rightIndex + 1], height[rightIndex]);
        }

        int trappedWatter = 0;
        for (int i = 0 ; i < nCells; ++i) {
            int currentHeigh = height[i];
            trappedWatter += Math.min(leftBiggest[i], rightBiggest[i]) - currentHeigh;
        }
        return trappedWatter;
    }
}