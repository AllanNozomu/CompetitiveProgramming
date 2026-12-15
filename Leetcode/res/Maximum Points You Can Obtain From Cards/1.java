// Problem: Leetcode 1423. Maximum Points You Can Obtain From Cards (maximum-points-you-can-obtain-from-cards)
// https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards
class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int currentPoints = 0;

        for (int i = 0; i < k; ++i) {
            currentPoints += cardPoints[i];
        }
        int maxPoints = currentPoints;
        for (int i = 0; i < k; ++i) {
            currentPoints -= cardPoints[k - 1 - i];
            currentPoints += cardPoints[cardPoints.length - 1 - i];
            maxPoints = Math.max(maxPoints, currentPoints);
        }

        return maxPoints;
    }
}